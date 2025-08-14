import javafx.scene.paint.Color;

import java.io.Serializable;

/**
 * the class which contains data about the colors used in
 * hexagonal visualisation
 */
public class MyColor implements Serializable {

    private  int fillRed;
    private int fillGreen;
    private int fillBlue;
    private double fillOpacity;

    private int strokeRed;
    private int strokeGreen;
    private int strokeBlue;
    private double strokeOpacity;


    /**
     * @return the amount of red color in the fill color
     */
    public int getFillRed() {
        return fillRed;
    }

    /**
     * sets the new amount of red in fill color.
     * @param fillRed has same meaning as return value of
     *               {@link #getFillRed()}
     */
    public void setFillRed(int fillRed) {
        if (fillRed >= 0 && fillRed <= 255) {
            this.fillRed = fillRed;
        }
    }

    /**
     * @return the amount of green color in the fill color
     */
    public int getFillGreen() {
        return fillGreen;
    }

    /** sets the new amount of green in fill color
     * @param fillGreen has same meaning as return value
     *                  of {@link #getFillGreen()}
     */
    public void setFillGreen(int fillGreen) {
        if (fillGreen >= 0 && fillGreen <= 255) {
            this.fillGreen = fillGreen;
        }
    }


    /**
     * @return the amount of blue color in the fill color
     */
    public int getFillBlue() {
        return fillBlue;
    }

    /**
     * sets new amount of blue in fill color
     * @param fillBlue has same meaning return value of {@link #getFillBlue()}
     */
    public void setFillBlue(int fillBlue) {
        if (fillBlue >= 0 && fillBlue <= 255) {
            this.fillBlue = fillBlue;
        }
    }

    /**
     * @return is the opacity used in fill color
     */
    public double getFillOpacity() {
        return fillOpacity;
    }

    /**
     * @param fillOpacity has the same meaning as return
     *                    value of {@link #getFillOpacity()}
     */
    public void setFillOpacity(double fillOpacity) {
        if (fillOpacity >= 0 && fillOpacity <= 1) {
            this.fillOpacity = fillOpacity;
        }
    }


    /**
     * @param fillColor is the fill color, used for
     *                  filling hexagon
     * @param strokeColor is used for coloring the stroke
     *                   of hexagon
     */
    public MyColor(Color fillColor,Color strokeColor){
        setFillColor(fillColor);
        setStrokeColor(strokeColor);

    }


    /**
     * @return the fill color, used for filling hexagon
     */
    public Color getFillColor(){
        return Color.rgb(getFillRed(),getFillGreen(),
                getFillBlue(),getFillOpacity());
    }

    /**
     * @return returns White color
     */
    public static Color getWhiteColor(){
        return Color.rgb(255,255,255,1);
    }

    /**
     * @return returns Black color
     */
    public static Color getBlackColor(){

        return Color.rgb(0,0,0,1);
    }

    /**
     * sets the fill color
     * @param fillColor has same meaning as return value
     *                  of {@link #getFillColor()}
     */
    public void setFillColor(Color fillColor){
        if (fillColor != null) {
            setFillRed((int) (255*fillColor.getRed()));
            setFillGreen((int) (255*fillColor.getGreen()));
            setFillBlue((int) (255*fillColor.getBlue()));
            setFillOpacity(fillColor.getOpacity());


        }
    }

    /**
     * @return   the color used for stroke of the hexagon
     */
    public Color getStrokeColor(){
        return Color.rgb(getStrokeRed(),getStrokeGreen(),
                getStrokeBlue(),getStrokeOpacity());
    }

    /** sets the new stroke color
     * @param strokeColor has same meaning as return
     *                    value of {@link #getStrokeColor()}
     */
    public void setStrokeColor(Color strokeColor){
        if (strokeColor != null){

            setStrokeRed((int) (255*strokeColor.getRed()));
            setStrokeGreen((int) (255*strokeColor.getGreen()));
            setStrokeBlue((int) (255*strokeColor.getBlue()));
            setStrokeOpacity(strokeColor.getOpacity());
        }
    }


    /**
     * @return  the amount of red color in
     *                        stroke color
     */
    public int getStrokeRed() {
        return strokeRed;
    }

    /**
     * sets the new amount of red in stroke
     * @param strokeRed has same meaning as return value
     *                  of {@link #getStrokeRed()}
     */
    public void setStrokeRed(int strokeRed) {
        if (strokeRed >= 0 && strokeRed <= 255) {
            this.strokeRed = strokeRed;
        }
    }

    /**
     * @return  the amount of green color in stroke
     */
    public int getStrokeGreen() {
        return strokeGreen;
    }

    /**
     * sets the new amount of green in stroke
     * @param strokeGreen   has same meaning as return
     *                      value of {@link #getStrokeGreen()}
     */
    public void setStrokeGreen(int strokeGreen) {
        if (strokeGreen >= 0 && strokeGreen <= 255) {
            this.strokeGreen = strokeGreen;
        }
    }

    /**
     * @return the amount of blue in stroke color
     */
    public int getStrokeBlue() {
        return strokeBlue;
    }

    /**
     * sets the new amount of blue in stroke
     * @param strokeBlue has same meaning as return value
     *                  of {@link #getStrokeBlue()}
     */
    public void setStrokeBlue(int strokeBlue) {
        if (strokeBlue >= 0 && strokeBlue <= 255) {
            this.strokeBlue = strokeBlue;
        }
    }

    /**
     * @return the opacity of stroke color
     */
    public double getStrokeOpacity() {
        return strokeOpacity;
    }

    /**
     * sets the new opacity of stroke color
     * @param strokeOpacity has same meaning as return
     *                      value of {@link #getStrokeOpacity()}
     */
    public void setStrokeOpacity(double strokeOpacity) {
        if (fillOpacity >= 0 && fillOpacity <= 1) {
            this.strokeOpacity = strokeOpacity;
        }
    }
}
