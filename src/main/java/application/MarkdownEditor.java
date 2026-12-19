package application;

import java.io.File;
import java.util.List;

import javafx.application.Application;
import javafx.stage.Stage;

// JavaFXアプリケーションの起動と各コンポーネントの組み立てを行うメインクラス。

/**
 * Markdownエディタアプリケーションのエントリーポイント。
 * <p>
 * HTML変換を担う {@link MarkdownRenderer}、UI描画を担う {@link EditorView}、
 * およびイベント・状態管理を担う {@link EditorController} を生成して結合し、メインウィンドウを起動する。
 * </p>
 */
public class MarkdownEditor extends Application {

    /**
     * JavaFXアプリケーションの起動時に各コンポーネントを初期化してウィンドウを表示する。
     *
     * @param primaryStage アプリケーションのプライマリステージ
     */
    @Override
    public void start(Stage primaryStage) {
        // 変換・描画・制御の責務ごとにクラスを分離し、初期設定値もコントローラとビューで共有して整合性を保つ
        MarkdownRenderer markdownRenderer = new MarkdownRenderer();
        EditorView view = new EditorView(
            primaryStage,
            EditorController.DEFAULT_WRAP_TEXT_ENABLED,
            EditorController.DEFAULT_OVERWRITE_MODE
        );
        EditorController controller = new EditorController(view, markdownRenderer);

        controller.initialize(resolveInitialFile());

        primaryStage.setScene(view.createScene());
        primaryStage.show();
    }

    /**
     * コマンドライン引数から起動時に開くファイルを解決する。
     * <p>
     * 「プログラムから開く」や {@code MarkdownEditor.exe test.md} のように
     * ファイルパスが渡された場合は、最初の無名引数を対象ファイルとして扱う。
     * 相対パスはカレントディレクトリ基準で絶対パスへ変換し、
     * 保存先が起動時の作業ディレクトリに引きずられないようにする。
     * </p>
     *
     * @return 起動時に開くファイル。引数がなければ {@code null}
     */
    private File resolveInitialFile() {
        List<String> unnamed = getParameters().getUnnamed();
        if (unnamed.isEmpty()) {
            return null;
        }
        return new File(unnamed.get(0)).getAbsoluteFile();
    }

    /**
     * アプリケーションを起動するメインメソッド。
     *
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        launch(args);
    }
}
