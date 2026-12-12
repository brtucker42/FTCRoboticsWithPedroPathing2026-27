package org.firstinspires.ftc.teamcode.kicking;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class EzPath4 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(35.1474, 7.6864, 90);
    private final Pose path1 = poseFactory.of(10.0615, 96.5197, 90);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
}
