import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.paint.Color;

import java.io.*;
import java.util.Arrays;


/**
 * the class where is the data about the application
 */
public class ConwayGameState implements  Serializable{

    private  int SIZE;
    private double hexagonWidth;
    private double hexagonHeight;
    private double gameWidth ;
    private double gameHeight;


    /**
     * The color of the stroke. Used by hexagons/cells
     * .Note that after load with different stroke, the
     * stroke must be set again to be used by
     * hexagons/cells.
     */
    public transient Color StrokeColor = MyColor.getBlackColor();
    private Hexagon[][] playground;
    private Hexagon[][] playgroundCopy;

    private static  int numberOfDiedByOverpopulation = 0;
    private static int numberOfDiedByUnderpopulation = 0;
    private static int numberOfReproduced = 0;

    private static final long serialVersionUID = 1L;


    private final static String fileName = "ConwayGame.txt";

    /**
     * @return the size of hexagonal grid
     */
    public  int getSIZE() {
        return SIZE;
    }

    /** sets the size of hexagonal grid
     * @param SIZE has same meaning as return value of {@link #getSIZE()}
     */
    public void setSIZE(int SIZE) {
        if (SIZE > 0) { this.SIZE = SIZE; }
    }

    /**
     * @return width of  hexagon
     */
    public double getHexagonWidth() { return hexagonWidth; }

    /**
     *  sets the width of hexagon
     * @param hexagonWidth has same meaning as
     *                     return
     *                     value
     *                     of {@link #getHexagonWidth()}
     *
     */


    public void setHexagonWidth(double hexagonWidth) {
        if (hexagonWidth >= 0) { this.hexagonWidth = hexagonWidth; }
        }



    /**
     * @return height of  hexagon
     */
    public double getHexagonHeight() { return hexagonHeight; }


    /**
     *  sets the height of hexagon
     * @param hexagonHeight has same meaning as return
     *                      value of {@link #getHexagonHeight()}
     *
     */



    public void setHexagonHeight(double hexagonHeight) {
        if (hexagonHeight >= 0) { this.hexagonHeight = hexagonHeight; }
    }



    /**
     * @return width of the hexagonalGrid
     */
    public double getGameWidth() {
        return gameWidth;
    }


    /** sets the width of the scene
     * @param gameWidth has same meaning as return value
     *                  of {@link #getGameWidth()}
     *
     */
    public void setGameWidth(double gameWidth) {
        if (gameWidth >= 0) { this.gameWidth = gameWidth; }
    }


    /**
     * @return height of the hexagonalGrid
     */
    public double getGameHeight() {
        return gameHeight;
    }

    /** sets the height of the scene
     * @param gameHeight has same meaning as return value
     *                  of {@link #getGameHeight()}
     *
     */
    public void setGameHeight(double gameHeight) {
        if (gameHeight >= 0) { this.gameHeight = gameHeight; }
    }

    /**
     *
     * changes the whole representation of grid
     *
     * @param playground is the representation of new
     *                   grid in 2 dimensional array
     * */

    public void setPlayground(Hexagon[][] playground) {
        this.playground = playground;
    }

    /**
     *
     * The new instance of hexagon is assigned to row and
     * col of the of the hexagonal grid

     * @param hexagon is the instance of  hexagon
     */
    public void setPlayground(Hexagon hexagon){
        if (hexagon.getRow() >= 0 &&  hexagon.getRow() < getSIZE()  && hexagon.getColumn() >= 0 && hexagon.getColumn() < getSIZE()){
            playground[hexagon.getRow()][hexagon.getColumn()] =
                    hexagon;
        }

    }


    /**
     * @return  the hexagonal grid represented as two
     * dimensional array
     */
    public Hexagon[][] getPlayground(){
        return playground;
    }
    /**
     *
     * changes the whole representation of grid
     *
     * @param row specifies in which row is the cell
     * @param col specifies in which column is the cell
     * @returns value of cell  , if is
     * out of bounds then it returns null
     * */
    public Hexagon getPlayground(int row,int col){
        if (row >= 0 && row < getSIZE() && col >= 0 && col < getSIZE()){
            return playground[row][col];
        }
        return null;
    }


    private Hexagon getPlaygroundCopy(int row, int col){
        if (row >= 0 && row < getSIZE() && col >= 0 && col < getSIZE()){
            return playgroundCopy[row][col];
        }
        return null;
    }
    /**
     * @return the copy of playground
     */
    private Hexagon[][] getPlaygroundCopy(){
        return playgroundCopy;
    }

    /**
     * sets the new copy of playground
     * @param array has same meaning as
     *              return value
     * of             {@link #getPlaygroundCopy()}
     */
    public void setPlaygroundCopy(Hexagon[][] array){
        playgroundCopy = array;
    }
    /**
     * @return number of cells that died because of
     * overpopulation
     */
    public int getNumberOfDiedByOverpopulation() { return numberOfDiedByOverpopulation; }


    /** sets number of died cells by overpopulation
     * @param numberOfDiedByOverpopulation is number of
     *                                     cells that
     *                                     died because
     *                                     of overpopulation
     */
    public void setNumberOfDiedByOverpopulation(int numberOfDiedByOverpopulation) {
        if (numberOfDiedByOverpopulation >= 0) {
            this.numberOfDiedByOverpopulation = numberOfDiedByOverpopulation;
        }
    }



    /**
     * @return number of cells died by underpopulation
     */
    public int getNumberOfDiedByUnderpopulation() {

        return numberOfDiedByUnderpopulation;
    }


    /** sets number of died cells by underpopulation
     * @param numberOfDiedByUnderpopulation has same
     *                                      meaning as
     *                                      return value
     *                                      of {@link #getNumberOfDiedByOverpopulation()}
     */
    public void setNumberOfDiedByUnderpopulation(int numberOfDiedByUnderpopulation) {
        if (numberOfDiedByUnderpopulation >= 0) {
            this.numberOfDiedByUnderpopulation = numberOfDiedByUnderpopulation;
        }
    }

    /**
     * @return number of reproduced cells
     */
    public int getNumberOfReproduced() {
        return numberOfReproduced;
    }

    /** sets number of reproduced cells
     * @param numberOfReproduced has same meaning as
     *                           return value of {@link #getNumberOfReproduced()}
     */
    public void setNumberOfReproduced(int numberOfReproduced) {
        if (numberOfReproduced >= 0) { this.numberOfReproduced = numberOfReproduced; }
    }


    /**
     * @param size has same meaning as return value of {@link #getSIZE()}
     */
    public ConwayGameState(int size) {
        setConfig(size,new Hexagon[size][size],600,600);
    }
    /**
     *  sets the new configuration of hexagonal grid
     * @param size is the size of hexagonal grid
     * @param array is the new representation of the
     *              hexagons
     * @param stageHeight is the initial width of stage
        @param stageWidth is the initial height of stage

     */
    public void setConfig(int size,Hexagon[][] array,
                          double stageWidth,
                          double stageHeight
                         ) {


        setConfig(size,array);
        setHexagon(stageWidth,stageHeight);
        setGameParam();

    }

    /**
     * @see #setConfig(int, Hexagon[][], double, double)
     */
    public void setConfig(int size,Hexagon[][] array){
        setSIZE(size);
        setPlayground(array);
    }

    /**
     * sets the properties of hexagons(hexagon width and
     * hexagon height)
     * @param stageWidth    the general width of stage
     * @param stageHeight the general height of stage
     */
    public  void setHexagon(double stageWidth,
                                     double stageHeight){
        setHexagonWidth(stageWidth/getSIZE());
        setHexagonHeight(stageHeight /getSIZE());

    }

    /**
     * @param ratioX is the ratio that sets width
     *               bigger/smaller/same
     * @param ratioY the ratio that sets height
     *               bigger/smaller/same
     */
    public  void setHexagonWithRatio(double ratioX,
                            double ratioY){
        setHexagonWidth(getHexagonWidth() * ratioX);
        setHexagonHeight(getHexagonHeight() * ratioY);

    }



    /**
     * gets the borders of hexagons, and sets it as width
     * and height of the playground
     */
    public void setGameParam(){
        setGameWidth( Calculation.borderX(getSIZE(),
                getHexagonWidth()));
        setGameHeight(Calculation.borderY
                (getSIZE(),
                        getHexagonHeight()));
    }



    /**
     *
     * save representation of game into a textfile
     *
     */
    public void save() throws Exception {
        ObjectOutputStream fs =
                new ObjectOutputStream(new FileOutputStream(fileName));
        fs.writeObject(this);
        fs.close();
    }
    /**
     *
     *
     * @return loaded representation of game from textfile
     */
    public static ConwayGameState load() throws Exception{
        ObjectInputStream is =
                new ObjectInputStream(new FileInputStream(fileName));
        ConwayGameState cgs = (ConwayGameState) is.readObject();
        is.close();
        return cgs;
    }
    private Hexagon[][] getCopy(Hexagon[][] playground){
        Hexagon[][] copy;
        if (playground != null){
            copy = new Hexagon[getSIZE()][getSIZE()];
            for (int i = 0; i < getSIZE(); i++) {
                if (playground[i] != null) {
                    for (int j = 0; j < getSIZE(); j++) {
                        Hexagon hexagon = getPlayground(i, j);
                        copy[i][j] =
                                new Hexagon().createHexagonCopy(hexagon);//=
                    }
                }
            }
            return copy;
        }
        return null;
    }
    /**
     *
     *
     * Updates the hexagons after 1 generation.It creates
     * copy of an array so the current changes don't
     * influence number of neigbours.
     */
    public void update(){
        playgroundCopy = getCopy(getPlayground());

        for (int row = 0; row < getSIZE(); row++) {
            for (int col = 0; col < getSIZE(); col++) {
                int numOfNeighbours = numberOfNeighboursAlive(row,col);
                Hexagon hexagon = getPlayground(row,col);
                if (hexagon != null) {
                    if (numOfNeighbours < 2 && hexagon.isAlive()) {//if a living cell has less than 2 neighbours,it dies
                        hexagon.setAlive(false);
                        setNumberOfDiedByUnderpopulation(getNumberOfDiedByUnderpopulation() + 1);
                    } else if (numOfNeighbours > 2 && hexagon.isAlive()) {//if a living cell has more than 2 neigbours, it dies

                        hexagon.setAlive(false);
                        setNumberOfDiedByOverpopulation(getNumberOfDiedByOverpopulation() + 1);
                    } else if (numOfNeighbours == 2 && hexagon.isAlive() == false ) {//if a dead cell has 2 neihbours, it becomes alive

                        hexagon.setAlive(true);
                        setNumberOfReproduced(getNumberOfReproduced() + 1);
                    } else if (hexagon.isAlive()) { hexagon.setOlderCell(); }
                }


            }
        }
    }
    /**
     *
     * @param row  row where is the cell located(counted
     *             from 0)
     * @param col column where is the cell located(counted
     *            from 0)
     * @return number of neighbours of the cell which are
     * alive
     */

    public int numberOfNeighboursAlive(int row,int col){
        int num = 0;

        for (int i = row - 1;i < row + 2 ; i++){

            if (row == i){
                if (getPlaygroundCopy(row,col - 1) != null &&  getPlaygroundCopy(row,col - 1).isAlive()){ num += 1; } //checking cell on left
                if (getPlaygroundCopy(row,col + 1) !=  null && getPlaygroundCopy(row,col + 1).isAlive()){ num += 1; }//checking cell on right
            }
            else {
                for (int j = col - 1 + (row % 2); j < col + 1 + (row % 2); j++) { //checking cells which are in different row
                    if (getPlaygroundCopy(i, j) != null && getPlaygroundCopy(i, j).isAlive()) num += 1;
                }
            }
        }

    return num;
    }

    /**
     * searches for all hexagons that are alive
     *
     * @return number of hexagons that are alive
     */
    public int numberOfAlive(){

        int num = 0;
        if (getPlayground() != null) {
            for (int row = 0; row < getSIZE(); row++) {
                for (int col = 0; col < getSIZE(); col++) {
                    Hexagon hexagon = getPlayground(row, col);
                    if (hexagon != null && hexagon.isAlive()) {
                        num += 1;
                    }
                }
            }

        }
        return num;
    }


}