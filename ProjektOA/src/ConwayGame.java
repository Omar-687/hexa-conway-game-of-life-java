import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.util.Duration;

/**
 * this class is responsible for running app, the
 * positioning of elements in Stage etc.
 */

public class ConwayGame extends Application {
    private  Button start = new Button("start");
    private  Button load = new Button("load");
    private Button save = new Button("save");
    private Button next = new Button("next");
    private Button clear = new Button("clear");
    private Button random = new Button("random");
    private Label numOfAlive = new Label(
            "  alive : " + 0);
    private Label numofReproduced = new Label("reproduced" +
            " : " + 0);
    private Tooltip reprod = new Tooltip("Died cell which" +
            " became alive because it had 2 neighbours " +
            "alive");


    private Label numOfDiedByUnderpopulation = new Label(
            "died by underpopulation : " + 0);
    private Tooltip underpop = new Tooltip("living cell " +
            "that " +
            "died because it had less than 2 neighbours " +
            "alive");

    private Label numOfDiedByOverPopulation = new Label("died by overpopulation : " + 0);
    private Tooltip overpop = new Tooltip("living cell " +
            "that died" +
            " because it had more than 2 neighbours " +
            "alive");



    private TextField sizeOfGrid = new TextField();
    private Tooltip sizeOfGridTooltip = new Tooltip(
            "Enter a " +
                    "number between 10 and 100");

    private Slider speed = new Slider(20,500,20);
    private Label info = new Label("speed");



    private ConwayGameState cs = new ConwayGameState(100);
    private boolean paused = true;
    private Stage primaryStage;

    private final ColorPicker strokeColorPicker = new ColorPicker();
    private Label strokeInfo = new Label("Stroke color ");

    private final ColorPicker outSideColorPicker = new ColorPicker();
    private Label outsideInfo = new Label("Outside color");


    private BorderPane root = new BorderPane();
    private HBox statistics = new HBox(
            numOfAlive,
            numOfDiedByUnderpopulation,
            numOfDiedByOverPopulation,numofReproduced); // elapsedTime,


    private VBox settings = new VBox(sizeOfGrid,
            outsideInfo
            ,outSideColorPicker
            ,strokeInfo,strokeColorPicker);



    private HBox buttons = new HBox(random,load,
            save,start,next,
            clear,info,speed);

    private HBox hBox;
    private  ConwayGround c = new ConwayGround();

    private static double   INIT_WIDTH = 800;//the size of
    // the
    // primary stage at the start
    private static double  INIT_HEIGHT = 600;

    /**
     * constructor of the application
     *
     */
    public ConwayGame()  {
    }

    /**
     *
     * shows the scene, and other configurations
     */

    @Override
    public void start(Stage primaryStage)  throws Exception{
        this.primaryStage = primaryStage;


        outSideColorPicker.setValue(MyColor.getBlackColor());
        strokeColorPicker.setValue(Color.BLACK);


        speed.setShowTickMarks(true);
        speed.setShowTickLabels(true);

        numOfDiedByOverPopulation.setTooltip(overpop);
        numOfDiedByUnderpopulation.setTooltip(underpop);
        numofReproduced.setTooltip(reprod);
        sizeOfGrid.setTooltip(sizeOfGridTooltip);



        buttons.setSpacing(20);
        settings.setSpacing(15);
        statistics.setSpacing(10);

        hBox = new HBox(c);
        root.setBottom(buttons);
        root.setRight(hBox);
        root.setTop(statistics);
        root.setLeft(settings);

        this.primaryStage.setWidth(INIT_WIDTH);
        this.primaryStage.setHeight(INIT_HEIGHT);

        statistics.setAlignment(Pos.CENTER);
        buttons.setAlignment(Pos.CENTER_RIGHT);


        sizeOfGrid.setPromptText("Enter the size!" );

        Scene scene = new Scene(root);

        outSideColorPicker.setOnAction(event -> {
            root.setBackground(new Background( new
                    BackgroundFill(outSideColorPicker.getValue(),null,null)));
        });
        strokeColorPicker.setOnAction(event -> {

            cs.StrokeColor = strokeColorPicker.getValue();
            c.updateAllHexagons(1,1,true);
            c.paintAll();

        });

        scene.widthProperty().addListener(
                new ChangeListener<Number>() {
                    @Override
                    public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                        double oldval = oldValue.doubleValue();
                        double newval =
                                newValue.doubleValue();
                        if (oldval != 0){
                            changeSizeOfComponents((newval/oldval),1);
                            c.paintAll();

                        }

                    }
                }
        );


        scene.heightProperty().addListener(
                new ChangeListener<Number>() {
                    @Override
                    public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                        double oldval = oldValue.doubleValue();
                        double newval =
                                newValue.doubleValue();
                        if (oldval != 0){
                            changeSizeOfComponents(1,
                                    (newval/oldval));
                            c.paintAll();
                        }
                    }
                }


        );

        scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
        this.primaryStage.setTitle("Conway's game of life");
        this.primaryStage.setScene(scene);

        this.primaryStage.show();

    }

    private  void changeSizeOfComponents(double ratioX,
                                  double ratioY){

            c.setWidth(c.getWidth()  * ratioX);
            c.setHeight(c.getHeight() * ratioY);
            cs.setHexagonWidth(cs.getHexagonWidth() * ratioX);
            cs.setHexagonHeight(cs.getHexagonHeight() * ratioY);
            c.updateAllHexagons(ratioX, ratioY,false);

            strokeColorPicker.setPrefSize(root.getWidth()*0.2,root.getHeight()*0.05);
            outSideColorPicker.setPrefSize(root.getWidth()*0.2,root.getHeight()*0.05);


            statistics.setSpacing(statistics.getSpacing()*ratioX);
            numOfAlive.setPrefWidth(numOfAlive.getWidth()*ratioX);
            numofReproduced.setPrefWidth(numofReproduced.getWidth() * ratioX);
            numOfDiedByUnderpopulation.setPrefWidth(numOfDiedByUnderpopulation.getWidth() * ratioX);
            numOfDiedByOverPopulation.setPrefWidth(numOfDiedByOverPopulation.getWidth() * ratioX);



            buttons.setSpacing(buttons.getSpacing()
         *ratioX);
            speed.setPrefSize(c.getWidth()*0.2,
                    speed.getHeight()*ratioY);
            random.setPrefSize(c.getWidth() * 0.1
                    , random.getHeight() * ratioY);
            load.setPrefSize(c.getWidth() * 0.1,
                    load.getHeight() * ratioY);
            save.setPrefSize(c.getWidth() * 0.1,
                    save.getHeight() * ratioY);
            start.setPrefSize(c.getWidth()  * 0.1,
                start.getHeight() * ratioY);
            next.setPrefSize(c.getWidth()* 0.1,
                    next.getHeight() * ratioY);
            clear.setPrefSize(c.getWidth() * 0.1,
                    clear.getHeight() * ratioY);
    }
    /**
     * this class is responsible for all animations, and
     * hexagonal grid.
     */
    class ConwayGround extends Canvas {


        /**
         * the constructor of the class which is
         * responsible for drawing hexagonal grid
         */
        public ConwayGround() {
            setSizeOfCanvas(cs.getGameWidth(),cs.getGameHeight());
            setFocusTraversable(true);
            Timeline t = new Timeline(1000);
            t.setCycleCount(Timeline.INDEFINITE);

            t.getKeyFrames().add(new KeyFrame(Duration.millis(20), event1 -> {
                Platform.runLater(
                        new Runnable() {
                            @Override
                            public void run() {
                                numOfAlive.setText(" alive " + ": " + cs.numberOfAlive());
                                numOfDiedByUnderpopulation.setText("died by underpopulation : " + cs.getNumberOfDiedByUnderpopulation());
                                numOfDiedByOverPopulation.setText("died by overpopulation : " + cs.getNumberOfDiedByOverpopulation());
                                numofReproduced.setText("reproduced : "  + cs.getNumberOfReproduced());
                            }
                        }
                );

            }));
            t.play();

            AnimationTimer tt = new AnimationTimer() {
                @Override
                public void handle(long now) {
                    cs.update();
                    paintAll();
                    try {
                        long x = (long) (speed.getValue());
                        Thread.sleep(x);
                    } catch (InterruptedException ignored) { }
                }
            };

            sizeOfGrid.setOnAction(
                    event -> {
                        try {
                            int size = Integer.parseInt(sizeOfGrid.getText());
                            if (size <= 100 && size >= 10) {
                                //size of grid can be a
                                // whole number from
                                // interval <10,100>
                                double oldSize =
                                        cs.getSIZE();
                                start.setText("start");
                                tt.stop();
                                cs.setConfig(size,
                                        new Hexagon[size][size]);

                                resizeGrid(cs.getHexagonWidth(),cs.getHexagonHeight(),oldSize,
                                        size);
                                paintAll();
                            }
                        } catch (Exception  e) {
                            e.printStackTrace();
                        }
                    }
            );


            start.setOnAction(event -> {
                paused = !paused;
                if (paused == false) {
                    start.setText("stop");
                    tt.start();

                } else {
                    start.setText("start");
                    tt.stop();
                }

            });

            next.setOnAction(event -> {
                    cs.update();
                    cs.setPlaygroundCopy(cs.getPlayground());
                    paintAll();
            });

            load.setOnAction(event -> {
                try {
                    double oldSize = cs.getSIZE();
                    ConwayGameState cs2 =
                            ConwayGameState.load();
                    cs.setConfig(cs2.getSIZE(),
                            new Hexagon[cs2.getSIZE()][cs2.getSIZE()]);

                    resizeGrid(cs.getHexagonWidth(),
                            cs.getHexagonHeight(),oldSize
                            ,cs2.getSIZE());
                    CopyHexagons(cs2.getPlayground(),cs.getPlayground());


                    start.setText("start");
                    tt.stop();
                    paintAll();
                } catch (Exception e) {
                    e.printStackTrace();
                } finally { System.out.println("Klikol si" +
                        " Load"); }


            });

            save.setOnAction(
                    event -> {
                        try {
                            cs.save();
                        } catch (Exception e) { e.printStackTrace(); }
                        finally { System.out.println(
                                "Klikol si Save"); }
                        event.consume();
                    }

            );
            random.setOnAction(event -> {
                generateRandomHexagons();
                paintAll();


            });
            clear.setOnAction(
                    event -> {
                        cs.setPlayground(new Hexagon[cs.getSIZE()][cs.getSIZE()]);
                        paintAll();
                    }
            );
            setOnMouseClicked(
                    event -> {
                        if (event.getButton() == MouseButton.PRIMARY ) { // && paused
                           Hexagon hexagon =
                                    Calculation
                                              .getHexagon(event.getX(),event.getY(),cs.getHexagonWidth(),cs.getHexagonHeight(),cs.getPlayground());
                            if (hexagon != null) {
                                hexagon.changeLivingStatus();
                                paintCell(hexagon,
                                        hexagon.getRow(),
                                        hexagon.getColumn());
                            }

                        }
                    }

            );

            paintAll();
        }

        private  void resizeGrid(double oldHexWidth,
                                 double oldHexHeight,
                                 double oldSize,
                                 double newSize){
            cs.setHexagonWithRatio((oldSize/newSize),
                    (oldSize/newSize));
            updateAllHexagons(cs.getHexagonWidth()/oldHexWidth,
                    cs.getHexagonHeight()/oldHexHeight,false);
            cs.setGameParam();
            setSizeOfCanvas(cs.getGameWidth(),cs.getGameHeight());

        }
        private  void CopyHexagons(Hexagon[][] hexagons,
                                   Hexagon[][] hexagonsCopy){
            if (hexagons != null && hexagonsCopy != null) {
                for (int i = 0; i < hexagons.length; i++) {
                    if (hexagons[i] != null && hexagonsCopy[i] != null){
                        for (int j = 0; j < hexagons[i].length; j++) {
                            Hexagon hexagon =
                                    hexagons[i][j];
                            hexagonsCopy[i][j] = hexagon.createHexagon(cs,i,j);
                            hexagonsCopy[i][j].setAge(hexagon.getAge());
                            hexagonsCopy[i][j].setColor(hexagon.getColor().getFillColor(),hexagon.getColor().getStrokeColor());


                        }
                    }
                }
            }
        }
        private void setSizeOfCanvas(double GameWidth,
                                     double  GameHeight){
            setWidth(GameWidth);
            setHeight(GameHeight);
        }

        private void paintAll(){
            GraphicsContext gc = getGraphicsContext2D();
            gc.setFill(Color.WHITE);
            gc.fillRect(0,0,getWidth(), getHeight());

            for (int row = 0; row < cs.getSIZE(); row++) {
                for (int col = 0; col < cs.getSIZE(); col++) {
                    Hexagon hexagon = cs.getPlayground(row,col);
                    paintCell(hexagon,row,col);
                }
            }
        }
        private void updateAllHexagons(double widthRatio,
                                       double heightRatio
                ,boolean strokeChange){
            for (int row = 0; row < cs.getSIZE(); row++) {//when resizing, the coordinates of center change, as well as width and height
                for (int col = 0; col < cs.getSIZE(); col++) {//is also used with change of stroke
                    Hexagon hexagon =
                            cs.getPlayground(row,col);
                    if (strokeChange && hexagon != null){
                        hexagon.setColor(hexagon.getColor().getFillColor(), cs.StrokeColor);
                    }
                    else if (strokeChange == false && hexagon != null){
                        hexagon.setCenterX(widthRatio * hexagon.getCenterX());
                        hexagon.setCenterY(heightRatio * hexagon.getCenterY());
                        hexagon.updateHexagon(widthRatio,
                                heightRatio);

                    }

                }
            }


        }
        private void generateRandomHexagons(){
            for (int i = 0; i < cs.getSIZE(); i++) {
                for (int j = 0; j < cs.getSIZE(); j++) {
                    double alive = Math.random();
                    Hexagon hexagon =
                            cs.getPlayground(i,j);
                    if (hexagon != null) {
                        if (alive > 0.5) {
                            int age = (int) Math.floor(Math.random() * 5) + 1;
                            if (age == 1) { hexagon.setAlive(true); }
                            else {
                                hexagon.setAge(age);
                                hexagon.setFillCol();
                            }

                        } else { hexagon.setAlive(false); }

                    }


                }
            }
        }
        private void paintCell(Hexagon hexagon,int row,int col){
            GraphicsContext gc = getGraphicsContext2D();

            if (row >= 0 && row < cs.getSIZE() && col >= 0 && col < cs.getSIZE()) {

                if (hexagon == null) {
                    hexagon = new Hexagon().createHexagon(cs,
                            row,col);
                    cs.setPlayground(hexagon);
                }
                    gc.setStroke(hexagon.getColor().getStrokeColor());
                    gc.setFill(hexagon.getColor().getFillColor());
                    gc.fillPolygon(hexagon.getListOfX(),
                            hexagon.getListOfY(),
                            6);
                    gc.strokePolygon(hexagon.getListOfX(),
                            hexagon.getListOfY()
                            , 6);
                }

            }

    }
 /**
     * launches the application
     * @param args includes command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}
