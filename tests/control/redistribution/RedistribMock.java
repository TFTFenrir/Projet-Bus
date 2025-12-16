package control.redistribution;


import station.Station;

import java.util.List;

public class RedistribMock extends RedistributionStrategy{
    public static int REDISTRIB_COUNT = 0;

    @Override
    public void redistribution(List<Station> stations) {
        RedistribMock.REDISTRIB_COUNT++;
    }

    public String toString() {
        return "ReistribMock";
    }
}
