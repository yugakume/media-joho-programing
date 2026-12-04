// 担当：金子
package content;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 【仮】まめちしきファイル（ID・見出し・説明のタブ区切り、UTF-8）を読む確認用クラス。
 * 本番の Trivia は JAR 内を getResourceAsStream で読む。読めなくても空の表を返し、ゲームを止めない。
 */
public final class TriviaFile {
    private TriviaFile() {
    }

    /** ファイルを読み、ID → 「見出し：説明」の表を返す。読めなければ空の表。 */
    public static Map<String, String> load(String path) {
        try (InputStream in = Files.newInputStream(Paths.get(path))) {
            return read(in);
        } catch (IOException e) {
            System.out.println("（まめちしきを読めなかったので表示しない: " + e.getMessage() + "）");
            return new LinkedHashMap<String, String>();
        }
    }

    /** 入力ストリームから読む（本番の getResourceAsStream でも同じ処理を使う想定）。 */
    static Map<String, String> read(InputStream in) throws IOException {
        Map<String, String> map = new LinkedHashMap<String, String>();
        BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        String line;
        while ((line = r.readLine()) != null) {
            if (line.trim().isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] cols = line.split("\t");
            if (cols.length == 3) {
                map.put(cols[0], cols[1] + "：" + cols[2]);
            }
        }
        return map;
    }
}
