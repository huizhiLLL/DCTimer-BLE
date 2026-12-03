package com.dctimer.model;

public class BLEDevice {
    public static final int TYPE_UNKNOWN = -1;
    public static final int TYPE_GIIKER_CUBE = 0;
    public static final int TYPE_GANI_CUBE = 1;
    public static final int TYPE_GAN_ROBOT = 3;
    public static final int TYPE_MOYU32_CUBE = 4;
    public static final int TYPE_QIYI_CUBE = 5;
    public static final int TYPE_QIYI_TIMER = 6;
    private String name;
    private String address;
    private String protocolAddress;
    private int connected;
    private int type;
    private boolean previouslyConnected;

    public BLEDevice(String name, String address) {
        this.name = name;
        this.address = address;
        this.protocolAddress = address;
        this.type = TYPE_UNKNOWN;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getProtocolAddress() {
        return protocolAddress;
    }

    public void setProtocolAddress(String protocolAddress) {
        this.protocolAddress = protocolAddress;
    }

    public int getConnected() {
        return connected;
    }

    public void setConnected(int connected) {
        this.connected = connected;
    }

    public int getType() {
        return type;
    }

    public boolean wasPreviouslyConnected() {
        return previouslyConnected;
    }

    public void setPreviouslyConnected(boolean previouslyConnected) {
        this.previouslyConnected = previouslyConnected;
    }

    public void setType(int type) {
        this.type = type;
    }
}
