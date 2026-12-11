package org.firstinspires.ftc.teamcode.kicking;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Path3 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.195, 8.7839, 180);
    private final Pose path1 = poseFactory.of(9.4111, 8.092, 180);
    private final Pose point2 = poseFactory.of(58.3428, 8.5174, -179.5019);
    private final Pose point3Start = poseFactory.of(58.3428, 8.5174, 180);
    private final Pose point3 = poseFactory.of(28.9379, 103.5439, 90);
    private final Pose point3Control1 = poseFactory.of(18.3866, 14.5425, 0);
    private final Pose point4 = poseFactory.of(9.3092, 117.0805, -179.5544);
    private final Pose point4Control1 = poseFactory.of(19.8286, 117.1623, 0);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).reverseTangent();
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4).tangent();
    }
}
