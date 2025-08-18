import java.math.BigDecimal;

/**
 * this class is used for mapping the coordinates into
 * individual hexagons(and checking if it is inside).It is
 * also used to find where the
 * hexagonal grid ends(border).
 */
public class Calculation {
    private static Calculation calculation;
    private Calculation(){ }
    /**
     * @return returns the static instance of this class
     */
    static Calculation getCalculation(){
        return calculation;
    }
    /**
     * @param row is the row where hexagon is
     * @param col is the column where hexagon is
     * @param hexagonWidth is the width of hexagon
     * @return the X coordinate of the center of hexagon
     */
    public static double getPixelX(int row,int col,
                                   double hexagonWidth)
    {
        double offsetX = hexagonWidth/2 - hexagonWidth/2 *
                   Math.cos(Math.toRadians( 30));
        //the width of circle/ellpise - the width of
        // hexagon
        if (row % 2 == 1){ return hexagonWidth + col*hexagonWidth - (offsetX * (col+1)) - (offsetX*(col+1)); }
        return hexagonWidth /2+ col*hexagonWidth - (offsetX * (col+1)) - (offsetX*col);

    }


    /**
     * @param row is the row where
     * @param hexagonHeight is the height of  hexagon
     * @return the Y coordinate of the center point of
     * the hexagon in the row
     */
    public static double getPixelY(int row,
                                   double hexagonHeight) {

        double   offsetY =
                  hexagonHeight/2 - (hexagonHeight/2)*Math.sin(Math
                     .toRadians(30));
        return  (hexagonHeight/2) +(row  * hexagonHeight) - offsetY*row;

    }

    /**
     * @param size is the size of hexagonal grid
     * @param hexagonWidth  is the width of hexagon
     * @return  the  width of hexagonal grid
     */
    public static double borderX(int size,
                                 double hexagonWidth){
        return getPixelX(1,size-1,hexagonWidth) + ((getPixelX(1,size,hexagonWidth) - getPixelX(1,size-1,hexagonWidth)) /2); //-

    }

    /**
     * @param size is the size of hexagonal grid
     * @param hexagonHeight is the height of hexagon
     * @return the height of the hexagonal grid
     */
    public static double borderY(int size,
                                 double hexagonHeight){
        return getPixelY(size-1,hexagonHeight) +  (hexagonHeight/2);
    }

    /**
     * @param pixelX  is the X coordinate on the stage
     * @param pixelY is the Y coordinate on the stage
     * @param hexagonWidth is the width of the hexagon
     * @param hexagonHeight is the height of the hexagon
     * @param hexagons  is the array of hexagons which
     *                  represent hexagonal grid
     * @return the hexagon which has inside point
     * (pixelX,pixelY)
     */
    public static Hexagon getHexagon(double pixelX,
                                     double pixelY,
                                     double hexagonWidth,
                                     double hexagonHeight,
                                     Hexagon[][] hexagons
            ){
        if (hexagons != null) {
            for (int i = 0; i < hexagons.length; i++) {
                if (hexagons[i] != null) {
                    for (int i1 = 0; i1 < hexagons[i].length; i1++) {
                        if (hexagons[i][i1] != null){
                        Hexagon h = hexagons[i][i1];
                        if (h.isInsideOfHexagon(pixelX, pixelY,
                                hexagonWidth, hexagonHeight)) {
                            return h;
                        } }

                    }
                }
            }
        }

        return null;


    }
}
