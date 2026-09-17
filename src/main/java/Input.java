public class Input {
    public double sensorWidth;
    public double sensorHeight;
    public double displayWidth;
    public double displayHeight;
    public double focal;

    public Input(double sensorWidth, double sensorHeight,
                 double displayWidth, double displayHeight, double focal)
    {
        this.sensorWidth = sensorWidth;
        this.sensorHeight = sensorHeight;
        this.displayWidth = displayWidth;
        this.displayHeight = displayHeight;
        this.focal = focal;
    }

    public double calculateFov() throws IllegalArgumentException
    {
        if (sensorWidth <= 0 || sensorHeight <= 0 ||
                displayWidth <= 0 || displayHeight <= 0 || focal <= 0) {
            throw new IllegalArgumentException("Inputs must be positive non-zero values");
        }

        if (displayWidth / displayHeight >= sensorWidth / sensorHeight) {
            /* calculate for horizontal fov */
            double hFOV = (2 * Math.atan(sensorWidth / (2 * focal)));
            /* convert to vertical fov */
            return Math.toDegrees(2 * Math.atan(Math.tan(hFOV/2) * displayHeight/displayWidth));
        } else {
            return Math.toDegrees(2 * Math.atan(sensorHeight / (2 * focal)));
        }
    }
}