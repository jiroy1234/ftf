public class Calculate {
    private static final float SENSOR_X = 36;
    private static final float SENSOR_Y = 24;

    public static float toFOV(float sensorWidth, float sensorHeight, float displayWidth, float displayHeight, int focal) throws IllegalArgumentException
    {
        if (sensorWidth <= 0 || sensorHeight <= 0 || displayWidth <= 0 || displayHeight <= 0 || focal <= 0) {
            throw new IllegalArgumentException("Inputs must be positive non-zero values");
        }
        if (displayWidth / displayHeight >= sensorWidth / sensorHeight) {
            // calculate for horizontal fov
            float hFOV = (float) (2 * Math.atan(sensorWidth / (2 * focal)));
            // convert to vertical fov
            return (float) Math.toDegrees(2 * Math.atan(Math.tan(hFOV/2) * displayHeight/displayWidth));
        } else {
            return (float) Math.toDegrees(2 * Math.atan(sensorHeight / (2 * focal)));
        }
    }
}
