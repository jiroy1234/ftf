public class Calculate {
    private static final float SENSOR_X = 36;
    private static final float SENSOR_Y = 24;

    public static float toFOV(float width, float height, int focal) throws IllegalArgumentException
    {
        if (width <= 0 || height <= 0 || focal <= 0) {
            throw new IllegalArgumentException("Inputs must be positive non-zero values");
        }
        if (width / height >= SENSOR_X / SENSOR_Y) {
            // calculate for horizontal fov
            float hFOV = (float) (2 * Math.atan(SENSOR_X / (2 * focal)));
            // convert to vertical fov
            return (float) Math.toDegrees(2 * Math.atan(Math.tan(hFOV/2) * height/width));
        } else {
            return (float) Math.toDegrees(2 * Math.atan(SENSOR_Y / (2 * focal)));
        }
    }
}
