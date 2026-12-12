package org.firstinspires.ftc.teamcode.kicking;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class EzPath3 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(107.7396, 137.1923, -90);
    private final Pose path1 = poseFactory.of(133.1391, 44.6233, -90);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
}
