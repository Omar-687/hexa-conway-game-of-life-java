import javafx.scene.paint.Color;

import java.awt.*;
import java.io.Serializable;

public class Hexagon  implements Serializable{
    private double[] listOfX;
    private double[] listOfY;

    private  double centerX;
    private double centerY;

    private int row;
    private int column;



    private  int age = 0;
    private MyColor color;
    private static int numOfPoints = 6;

    /**
     * @return the list of X coordinates of points in
     * hexagon which are used for hexagon visualisation
     */
    public double[] getListOfX() {
        return listOfX;
    }


    /**
     *     Assigns the current list to new list.
     *     <p>When new list
     * is null or its length is not 6, then it doesn't
     * assign.</p>
     *
     * @param listOfX same meaning as the return
     *                      value of {@link #getListOfX()}
     */
    public void setListOfX(double[] listOfX) {
        if (listOfX != null && listOfX.length == 6) {
            this.listOfX = listOfX;
        }
    }

    /**
     * @return the list of Y coordinates of points in
     * hexagon
     */
    public double[] getListOfY() {
        return listOfY;
    }

    /**
     *
     *     Assigns the current list to new list.
     *     <p>When new list
     * is null or its length is not 6, then it doesn't
     * assign.
     </p>
     * @param listOfY has same meaning as the return
     *                value of
     * {@link #getListOfY()}.
     *
     */
    public void setListOfY(double[] listOfY) {
        if (listOfY != null && listOfY.length == 6) {
            this.listOfY = listOfY;
        }
    }

    /**
     * @return the X coordinate of the center of
     * circumfered circle, where is the inscribed hexagon
     */
    public double getCenterX() {
        return centerX;
    }

    /**     sets new X coordinate of center
     * @param centerX has same meaning as the return
     *                value of {@link #getCenterX()}
     */
    public void setCenterX(double centerX) {
        if (centerX >= 0) {
            this.centerX = centerX;
        }
    }

    /**
     * @return the Y coordinate of the centre of
     * circumfered circle, where is hexagon inscribed
     */
    public double getCenterY() {

        return centerY;
    }

    /**
     * @param centerY has same meaning as return value of
     *               {@link #getCenterX()}
     */
    public void setCenterY(double centerY) {
        if (centerY >= 0) {
            this.centerY = centerY;
        }
    }




    /**
     * @return the age of the hexagon
     */
    public int getAge() {
        return age;
    }

    /**
     * Changes the age,but only if the @param age is in
     * a whole number between 0 and 5.
     * @param age has same meaning as
     *            return value of {@link #getAge()}
     */
    public void setAge(int age) {
        if (age >= 0 && age <= 5) {
            this.age = age;
        }

    }

    /**
     * @return the row where is hexagon placed in
     *                  hexagonal grid
     */
    public int getRow() {
        return row;
    }

    /**
     * sets the row, is counted from 0
     * @param row has the same meaning as return value of
     *           {@link #getRow()}
     */
    public void setRow(int row) {
        if (row >= 0) { this.row = row; }
    }


    /**
     * @return the column where is hexagon placed
     *                     in hexagonal grid
     */
    public int getColumn() {
        return column;
    }



    /**
     * sets the column, is counted from 0
     * @param column has same meaning as return value of
     *               {@link #getColumn()}
     */
    public void setColumn(int column) {
        if (column >= 0) { this.column = column; }
    }


    /**
     * @return the class resposible for colors used in
     * hexagon visualisation
     */
    public MyColor getColor(){
        return color;
    }

    /**
     * @param fillColor the color used for filling the
     *                  hexagon
     * @param strokeColor the color used for hexagon's
     *                    stroke
     */
    public void setColor(Color fillColor,Color strokeColor){

        this.color = new MyColor(fillColor,strokeColor);
    }


    private static int getNumOfPoints() {
        return numOfPoints;
    }

    /**
     * default constructor of the class
     */
    public Hexagon(){

    }
    /**
     * Constructor of the class
     *
     * @param row has same meaning as return value of {@link #getRow()}
     * @param column has same meaning as return value of {@link #getColumn()}
     * @param listOfX has same meaning as the return  value
     *                of {@link #getListOfX()}
     * @param listOfY has same meaning as the return  value of {@link #getListOfY()}.
     * @param centerX has same meaning as the return  value of {@link #getCenterX()}
     * @param centerY has  same meaning as return value of     {@link #getCenterX()}
     * @param color has same meaning as return value of
     *              {@link #getColor()}
     * @param age has same meaning as return value of {@link #getAge()}
     */
    public Hexagon(int row, int column, double[] listOfX,
                   double[] listOfY,
                   double centerX, double centerY,
                   MyColor color,int age) { //,

        setRow(row);
        setColumn(column);
        setListOfX(listOfX);
        setListOfY(listOfY);
        setCenterX(centerX);
        setCenterY(centerY);
        setColor(color.getFillColor(),color.getStrokeColor());
        setAge(age);
        if (getAge() > 1) {
            setFillCol();
        }

    }


    /**
     * @param pixelX is the X coordinate of pixel
     * @param pixelY is the Y coordinate of pixel
     * @param hexagonWidth is the width of hexagon
     * @param hexagonHeight is the height of the hexagon
     * @return  if is the point in position (pixelX,
     * pixelY) inside of the hexagon
     */
    public boolean isInsideOfHexagon(
            double pixelX, double pixelY,
            double hexagonWidth,
            double hexagonHeight) {

        double radiusX = hexagonWidth / 2;
        double radiusY = hexagonHeight/2;

        return Math.pow(pixelX - getCenterX(),2)/Math.pow(radiusX,2)  + Math.pow(pixelY - getCenterY(),2)/Math.pow(radiusY,2) <= 1;
   /*
   we have to find if the point is in circumfered
   ellipse(because with having one of radii different the
    circle becomes the ellipse),
   and if it  has radiusX and radiusY the
   same is then it is a circle

    */


    }

    /**
     * Assigns status to hexagon,w
     * and  changes the  age  accordingly
     * @param alive the status which we assign to hexagon
     *
     */
    public void setAlive(boolean alive) {
        if (getColor() != null) {
            if (alive) {
                getColor().setFillColor(MyColor.getBlackColor());
                setAge(1);
            } else {
                getColor().setFillColor(MyColor.getWhiteColor());
                setAge(0);
            }
        }
    }

    /**
     * @return whether it is true or false that the
     * hexagon is alive, age = 0 - dead cell, age > 0-
     * alive cell
     */
    public boolean isAlive() {
        return getAge() > 0;
    }

    /**
     * changes status to its opposite
     */
    public void changeLivingStatus(){
        setAlive(!isAlive());
    }


    /**
     * increases age of the hexagon, as well as the
     * graphical changes with age
     */
    public void setOlderCell(){
        if (isAlive()){
            setAge(getAge() + 1);
            setFillCol();
        }
    }

    /**
     * changes the fill color  depending on the age
     */
    public void setFillCol(){
        if (getColor() != null) {
            getColor().setFillRed(getAge() * 40);
            getColor().setFillGreen(getAge() * 40);
            getColor().setFillBlue(getAge() * 40);
            getColor().setFillOpacity(1);
        }
    }

    /**
     * @param cs the class where are located
     *          important parameters for creating the
     *           hexagon
     * @param row has  the same meaning as return value of    {@link #getRow()}
     * @param col has  the same meaning as return value
     *            of    {@link #getColumn()}
     * @return  the instance of new Hexagon
     */
    public  Hexagon createHexagon(ConwayGameState cs, int row, int col) {
            if (cs == null){
                return null;
            }
            double[] listOfX = new double[getNumOfPoints()];
            double[] listOfY = new double[getNumOfPoints()];
            double centerX = Calculation.getPixelX(row, col, cs.getHexagonWidth());
            double centerY = Calculation.getPixelY(row, cs.getHexagonHeight());

            double angle = 30;
            for (int pointIndex = 0; pointIndex < getNumOfPoints(); pointIndex++) {
//30,90,150,210,270,330 the angles
                listOfX[pointIndex] =
                        centerX + (cs.getHexagonWidth() / 2) * Math.cos(Math.toRadians(angle + 60 * pointIndex));
                listOfY[pointIndex] =
                        centerY + (cs.getHexagonHeight() / 2) * Math.sin(Math.toRadians(angle + 60 * pointIndex));
            }
            return new Hexagon(row, col, listOfX, listOfY,
                    centerX, centerY,
                    new MyColor(MyColor.getWhiteColor(),
                            cs.StrokeColor), 0);


    }


    /**
     * sets the new parameters of the hexagon,makes
     * hexagon bigger/smaller/same
     *
     * @param widthRatio the scale ratio height. <p> if
     *                   >1 it
     *                  is
     *                   bigger than before,if <1 then it
     *                   is smaller
     *                   </p>
     *  <br></br>
     * @param heightRatio the scale ratio for height.<p> if
     *                    >1 it is
     *      *                   bigger than before,if <1 then it
     *      *                   is smaller
     *                    </p>
     */
    public void updateHexagon(double widthRatio,
                              double heightRatio){

            double[] listOfX = getListOfX();
            double[] listOfY = getListOfY();
            for (int pointIndex = 0; pointIndex < getNumOfPoints(); pointIndex++) {
                listOfX[pointIndex] =
                        widthRatio * listOfX[pointIndex];
                listOfY[pointIndex] =
                        heightRatio * listOfY[pointIndex];
            }

            setListOfX(listOfX);
            setListOfY(listOfY);


        }


    /**
     * Creates copy of hexagon, which is located in
     * different place in memory
     *
     * @param hexagon is the instance of hexagon
     * @return the copy of the instance
     */
    public  Hexagon createHexagonCopy(Hexagon hexagon){
        if (hexagon == null){
            return null;
        }


        return new Hexagon(hexagon.getRow(),
                hexagon.getColumn(),
                hexagon.getListOfX(),
                hexagon.getListOfY(),
                hexagon.getCenterX(),
                hexagon.getCenterY(), hexagon.getColor(),
                hexagon.getAge());

    }




}
