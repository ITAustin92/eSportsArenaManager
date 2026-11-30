package com.grupo18.tournament_service.services;

import com.grupo18.tournament_service.exceptions.TournamentException;
import com.grupo18.tournament_service.models.TournamentBanner;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

final class BannerImage {

	private static final int MAX_BYTES = 1024 * 1024;
	private static final byte[] PNG = { (byte) 0x89, 'P', 'N', 'G', 13, 10, 26, 10 };
	private static final byte[] JPEG = { (byte) 0xff, (byte) 0xd8, (byte) 0xff };

	private BannerImage() {}

	static TournamentBanner parse(Long tournamentId, String dataUrl) {
		int comma = dataUrl.indexOf(',');
		if (comma < 0 || comma > 30) {
			throw new TournamentException("Selecciona un banner PNG, JPEG o WebP");
		}
		String type = switch (dataUrl.substring(0, comma)) {
			case "data:image/png;base64" -> "image/png";
			case "data:image/jpeg;base64" -> "image/jpeg";
			case "data:image/webp;base64" -> "image/webp";
			default -> throw new TournamentException("Selecciona un banner PNG, JPEG o WebP");
		};
		if (dataUrl.length() - comma - 1 > ((MAX_BYTES + 2) / 3) * 4) {
			throw new TournamentException("El banner no puede superar 1 MB");
		}
		String base64 = dataUrl.substring(comma + 1);
		byte[] image;
		try {
			image = Base64.getDecoder().decode(base64);
		} catch (IllegalArgumentException invalidBase64) {
			throw new TournamentException("El archivo del banner no es válido");
		}
		if (image.length > MAX_BYTES) {
			throw new TournamentException("El banner no puede superar 1 MB");
		}
		boolean valido = switch (type) {
			case "image/png" -> empiezaCon(image, PNG);
			case "image/jpeg" -> empiezaCon(image, JPEG);
			default -> empiezaCon(image, "RIFF".getBytes(StandardCharsets.US_ASCII)) &&
				image.length >= 12 &&
				"WEBP".equals(new String(image, 8, 4, StandardCharsets.US_ASCII));
		};
		if (!valido) {
			throw new TournamentException("El contenido del banner no coincide con el formato");
		}
		return new TournamentBanner(tournamentId, type, base64);
	}

	private static boolean empiezaCon(byte[] content, byte[] prefix) {
		return (
			content.length > prefix.length &&
			Arrays.equals(content, 0, prefix.length, prefix, 0, prefix.length)
		);
	}
}
