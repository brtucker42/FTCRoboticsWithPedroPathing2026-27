package org.firstinspires.ftc.teamcode.kicking;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
public class Path2 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 180);
    private final Pose path1 = poseFactory.of(8.6504, 7.9352, 180);
    private final Pose point2Start = poseFactory.of(8.6504, 7.9352, 180);
    private final Pose point2 = poseFactory.of(55.6415, 19.9389, 185);
    private final Pose point2Control1 = poseFactory.of(39.0692, 10.1342, 0);
    private final Pose point3 = poseFactory.of(26.4888, 78.2136, 80.8214);
    private final Pose point3Control1 = poseFactory.of(18.0311, 25.8703, 0);
    private final Pose point4 = poseFactory.of(9.3146, 96.0668, -179.9575);
    private final Pose point4Control1 = poseFactory.of(31.07, 96.0829, 0);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3).tangent();
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4).tangent();
    }
}
