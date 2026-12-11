/**
 * The purpose of this class is to model a television
 * [Your Name] and [Today's Date]
 */
public class Television {
    // Constant fields (cannot change once created)
    private final String MANUFACTURER; // Brand name of the television
    private final int SCREEN_SIZE;     // Screen size in inches

    // Instance state fields
    private boolean powerOn; // True if power is on, false if off
    private int channel;     // Current station/channel
    private int volume;      // Loudness level (0 is no sound)

    /**
     * Constructs a Television with a given manufacturer and screen size.
     * Initializes powerOn to false, volume to 20, and channel to 2.
     *
     * @param brand the manufacturer of the television
     * @param size  the screen size of the television
     */
    public Television(String brand, int size) {
        MANUFACTURER = brand;
        SCREEN_SIZE = size;
        powerOn = false;
        volume = 20;
        channel = 2;
    }

    /**
     * Sets the channel to the specified station.
     *
     * @param station the desired channel number
     */
    public void setChannel(int station) {
        channel = station;
    }

    /**
     * Toggles the power state between on (true) and off (false).
     */
    public void power() {
        powerOn = !powerOn;
    }

    /**
     * Increases the volume by 1.
     */
    public void increaseVolume() {
        volume++;
    }

    /**
     * Decreases the volume by 1.
     */
    public void decreaseVolume() {
        volume--;
    }

    /**
     * Returns the current channel.
     *
     * @return the value stored in channel
     */
    public int getChannel() {
        return channel;
    }

    /**
     * Returns the current volume.
     *
     * @return the value stored in volume
     */
    public int getVolume() {
        return volume;
    }

    /**
     * Returns the television's manufacturer.
     *
     * @return the constant MANUFACTURER value
     */
    public String getManufacturer() {
        return MANUFACTURER;
    }

    /**
     * Returns the television's screen size.
     *
     * @return the constant SCREEN_SIZE value
     */
    public int getScreenSize() {
        return SCREEN_SIZE;
    }
}