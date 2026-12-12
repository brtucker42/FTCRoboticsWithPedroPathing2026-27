package org.firstinspires.ftc.teamcode.kicking;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class EzPath2 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(132.5119, 9.0975, 90);
    private final Pose path1 = poseFactory.of(132.8255, 30.3557, 90);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }
}
