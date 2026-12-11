package org.firstinspires.ftc.teamcode.kicking;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Path1 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(55, 8, 180);
    private final Pose point1 = poseFactory.of(8.6383, 8.0537, 180);
    private final Pose point2Start = poseFactory.of(8.6383, 8.0537, 180);
    private final Pose point2 = poseFactory.of(61.7953, 8.4029, 180);
    private final Pose point3 = poseFactory.of(8.8619, 94.8075, -92.9993);
    private final Pose point3Control1 = poseFactory.of(4.7745, 16.7953, 0);

    public Path path1() {
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point2, point3Control1, point3).reverseTangent();
    }
}
