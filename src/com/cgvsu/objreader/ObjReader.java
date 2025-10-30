package com.cgvsu.objreader;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ObjReader implements ModelReader {

//	private static final String OBJ_VERTEX_TOKEN = "v";
//	private static final String OBJ_TEXTURE_TOKEN = "vt";
//	private static final String OBJ_NORMAL_TOKEN = "vn";
//	private static final String OBJ_FACE_TOKEN = "f";
//
//	public static Model read(String fileContent) {
//		Model result = new Model();
//
//		int lineInd = 0;
//		Scanner scanner = new Scanner(fileContent);
//		while (scanner.hasNextLine()) {
//			final String line = scanner.nextLine();
//			ArrayList<String> wordsInLine = new ArrayList<String>(Arrays.asList(line.split("\\s+")));
//			if (wordsInLine.isEmpty()) {
//				continue;
//			}
//
//			final String token = wordsInLine.get(0);
//			wordsInLine.remove(0);
//
//			++lineInd;
//			switch (token) {
//				// Для структур типа вершин методы написаны так, чтобы ничего не знать о внешней среде.
//				// Они принимают только то, что им нужно для работы, а возвращают только то, что могут создать.
//				// Исключение - индекс строки. Он прокидывается, чтобы выводить сообщение об ошибке.
//				// Могло быть иначе. Например, метод parseVertex мог вместо возвращения вершины принимать вектор вершин
//				// модели или сам класс модели, работать с ним.
//				// Но такой подход может привести к большему количеству ошибок в коде. Например, в нем что-то может
//				// тайно сделаться с классом модели.
//				// А еще это портит читаемость
//				// И не стоит забывать про тесты. Чем проще вам задать данные для теста, проверить, что метод рабочий,
//				// тем лучше.
//				case OBJ_VERTEX_TOKEN -> result.vertices.add(parseVertex(wordsInLine, lineInd));
//				case OBJ_TEXTURE_TOKEN -> result.textureVertices.add(parseTextureVertex(wordsInLine, lineInd));
//				case OBJ_NORMAL_TOKEN -> result.normals.add(parseNormal(wordsInLine, lineInd));
//				case OBJ_FACE_TOKEN -> result.polygons.add(parseFace(wordsInLine, lineInd));
//				default -> {}
//			}
//		}
//
//		return result;
//	}
//
//	// Всем методам кроме основного я поставил модификатор доступа protected, чтобы обращаться к ним в тестах
//	protected static Vector3f parseVertex(final ArrayList<String> wordsInLineWithoutToken, int lineInd) {
//		try {
//			return new Vector3f(
//					Float.parseFloat(wordsInLineWithoutToken.get(0)),
//					Float.parseFloat(wordsInLineWithoutToken.get(1)),
//					Float.parseFloat(wordsInLineWithoutToken.get(2)));
//
//		} catch(NumberFormatException e) {
//			throw new ObjReaderException("Failed to parse float value.", lineInd);
//
//		} catch(IndexOutOfBoundsException e) {
//			throw new ObjReaderException("Too few vertex arguments.", lineInd);
//		}
//	}
//
//	protected static Vector2f parseTextureVertex(final ArrayList<String> wordsInLineWithoutToken, int lineInd) {
//		try {
//			return new Vector2f(
//					Float.parseFloat(wordsInLineWithoutToken.get(0)),
//					Float.parseFloat(wordsInLineWithoutToken.get(1)));
//
//		} catch(NumberFormatException e) {
//			throw new ObjReaderException("Failed to parse float value.", lineInd);
//
//		} catch(IndexOutOfBoundsException e) {
//			throw new ObjReaderException("Too few texture vertex arguments.", lineInd);
//		}
//	}
//
//	protected static Vector3f parseNormal(final ArrayList<String> wordsInLineWithoutToken, int lineInd) {
//		try {
//			return new Vector3f(
//					Float.parseFloat(wordsInLineWithoutToken.get(0)),
//					Float.parseFloat(wordsInLineWithoutToken.get(1)),
//					Float.parseFloat(wordsInLineWithoutToken.get(2)));
//
//		} catch(NumberFormatException e) {
//			throw new ObjReaderException("Failed to parse float value.", lineInd);
//
//		} catch(IndexOutOfBoundsException e) {
//			throw new ObjReaderException("Too few normal arguments.", lineInd);
//		}
//	}
//
//	protected static Polygon parseFace(final ArrayList<String> wordsInLineWithoutToken, int lineInd) {
//		ArrayList<Integer> onePolygonVertexIndices = new ArrayList<Integer>();
//		ArrayList<Integer> onePolygonTextureVertexIndices = new ArrayList<Integer>();
//		ArrayList<Integer> onePolygonNormalIndices = new ArrayList<Integer>();
//
//		for (String s : wordsInLineWithoutToken) {
//			parseFaceWord(s, onePolygonVertexIndices, onePolygonTextureVertexIndices, onePolygonNormalIndices, lineInd);
//		}
//
//		Polygon result = new Polygon();
//		result.setVertexIndices(onePolygonVertexIndices);
//		result.setTextureVertexIndices(onePolygonTextureVertexIndices);
//		result.setNormalIndices(onePolygonNormalIndices);
//		return result;
//	}
//
//	// Обратите внимание, что для чтения полигонов я выделил еще один вспомогательный метод.
//	// Это бывает очень полезно и с точки зрения структурирования алгоритма в голове, и с точки зрения тестирования.
//	// В радикальных случаях не бойтесь выносить в отдельные методы и тестировать код из одной-двух строчек.
//	protected static void parseFaceWord(
//			String wordInLine,
//			ArrayList<Integer> onePolygonVertexIndices,
//			ArrayList<Integer> onePolygonTextureVertexIndices,
//			ArrayList<Integer> onePolygonNormalIndices,
//			int lineInd) {
//		try {
//			String[] wordIndices = wordInLine.split("/");
//			switch (wordIndices.length) {
//				case 1 -> {
//					onePolygonVertexIndices.add(Integer.parseInt(wordIndices[0]) - 1);
//				}
//				case 2 -> {
//					onePolygonVertexIndices.add(Integer.parseInt(wordIndices[0]) - 1);
//					onePolygonTextureVertexIndices.add(Integer.parseInt(wordIndices[1]) - 1);
//				}
//				case 3 -> {
//					onePolygonVertexIndices.add(Integer.parseInt(wordIndices[0]) - 1);
//					onePolygonNormalIndices.add(Integer.parseInt(wordIndices[2]) - 1);
//					if (!wordIndices[1].equals("")) {
//						onePolygonTextureVertexIndices.add(Integer.parseInt(wordIndices[1]) - 1);
//					}
//				}
//				default -> {
//					throw new ObjReaderException("Invalid element size.", lineInd);
//				}
//			}
//
//		} catch(NumberFormatException e) {
//			throw new ObjReaderException("Failed to parse int value.", lineInd);
//
//		} catch(IndexOutOfBoundsException e) {
//			throw new ObjReaderException("Too few arguments.", lineInd);
//		}
//	}
		private static final String OBJ_VERTEX_TOKEN = "v";
		private static final String OBJ_TEXTURE_TOKEN = "vt";
		private static final String OBJ_NORMAL_TOKEN = "vn";
		private static final String OBJ_FACE_TOKEN = "f";

		@Override
		public  Model read(String fileContent) throws ObjReaderException {
			Model result = new Model();
			int lineInd = 0;
			Scanner scanner = new Scanner(fileContent);
			while (scanner.hasNextLine()) {
				++lineInd;
				String line = scanner.nextLine().trim();

				if (line.isEmpty() || line.startsWith("#")) continue;

				// Бросаем все неоднородные пробелы, табы, возможные странные символы
				line = line.replace(",", " ").replace("\t", " ").replace("\u00A0", " ");
				ArrayList<String> words = new ArrayList<>(Arrays.asList(line.split("\\s+")));
				if (words.isEmpty()) continue;
				String token = words.remove(0);

				switch (token) {
					case OBJ_VERTEX_TOKEN -> result.vertices.add(parseVertex(words, lineInd));
					case OBJ_TEXTURE_TOKEN -> result.textureVertices.add(parseTextureVertex(words, lineInd));
					case OBJ_NORMAL_TOKEN -> result.normals.add(parseNormal(words, lineInd));
					case OBJ_FACE_TOKEN -> result.polygons.add(parseFace(words, lineInd));
					default -> {
						// Игнорируем неизвестные теги (например, "o", "s", "usemtl")
					}
				}
			}
			return result;
		}

		protected static Vector3f parseVertex(final ArrayList<String> args, int lineInd) throws ObjReaderException {
			try {
				if (args.size() < 3) throw new IndexOutOfBoundsException();
				return new Vector3f(
						Float.parseFloat(args.get(0)),
						Float.parseFloat(args.get(1)),
						Float.parseFloat(args.get(2)));
			} catch (Exception e) {
				throw new ObjReaderException("Invalid vertex format.", lineInd);
			}
		}

		protected static Vector2f parseTextureVertex(final ArrayList<String> args, int lineInd) throws ObjReaderException {
			try {
				if (args.size() < 2) throw new IndexOutOfBoundsException();
				return new Vector2f(
						Float.parseFloat(args.get(0)),
						Float.parseFloat(args.get(1)));
			} catch (Exception e) {
				throw new ObjReaderException("Invalid texture vertex format.", lineInd);
			}
		}

		protected static Vector3f parseNormal(final ArrayList<String> args, int lineInd) throws ObjReaderException {
			try {
				if (args.size() < 3) throw new IndexOutOfBoundsException();
				return new Vector3f(
						Float.parseFloat(args.get(0)),
						Float.parseFloat(args.get(1)),
						Float.parseFloat(args.get(2)));
			} catch (Exception e) {
				throw new ObjReaderException("Invalid normal format.", lineInd);
			}
		}

		protected static Polygon parseFace(final ArrayList<String> words, int lineInd) throws ObjReaderException {
			Polygon result = new Polygon();
			ArrayList<Integer> v = new ArrayList<>();
			ArrayList<Integer> vt = new ArrayList<>();
			ArrayList<Integer> vn = new ArrayList<>();

			for (String s : words) {
				parseFaceWord(s, v, vt, vn, lineInd);
			}

			result.setVertexIndices(v);
			result.setTextureVertexIndices(vt);
			result.setNormalIndices(vn);
			return result;
		}

		protected static void parseFaceWord(
				String word,
				ArrayList<Integer> vertexIndices,
				ArrayList<Integer> textureIndices,
				ArrayList<Integer> normalIndices,
				int lineInd) throws ObjReaderException {

			try {
				String[] tokens = word.split("/");

				Integer v = parseRelativeIndex(tokens, 0, vertexIndices.size(), lineInd);
				Integer vt = tokens.length > 1 && !tokens[1].isEmpty()
						? parseRelativeIndex(tokens, 1, textureIndices.size(), lineInd)
						: null;
				Integer vn = tokens.length > 2 && !tokens[2].isEmpty()
						? parseRelativeIndex(tokens, 2, normalIndices.size(), lineInd)
						: null;

				if (v != null) vertexIndices.add(v);
				if (vt != null) textureIndices.add(vt);
				if (vn != null) normalIndices.add(vn);

				} catch (ObjReaderException e) {
					throw e;
			} catch (Exception e) {
				throw new ObjReaderException("Invalid face format.", lineInd);
				}
		}

		private static int parseRelativeIndex(String[] tokens, int position, int currentCount, int lineInd) throws ObjReaderException {
			try {
				int idx = Integer.parseInt(tokens[position]);
				if (idx > 0) {
					return idx - 1; // OBJ — с 1
				} else if (idx < 0) {
					int converted = currentCount + idx;
					if (converted < 0)
						throw new ObjReaderException("Negative index out of range: " + idx, lineInd);
					return converted;
				} else {
					throw new ObjReaderException("Zero is invalid OBJ index.", lineInd);
				}
			} catch (NumberFormatException e) {
				throw new ObjReaderException("Invalid numeric index.", lineInd);
			}
	}

}

