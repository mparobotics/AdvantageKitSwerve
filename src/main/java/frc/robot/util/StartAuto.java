package frc.robot.util;

import static edu.wpi.first.units.Units.Meters;

import com.pathplanner.lib.path.PathPlannerPath;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.units.measure.Distance;

public class StartAuto {

  /**
   * @return a Pose2d from the start of a pathplanner path.
   */
  public static Pose2d atPath(String pathName) {
    try {
      return PathPlannerPath.fromPathFile(pathName).getStartingHolonomicPose().get();
    } catch (Exception e) {
      System.out.println("Failed to get path starting pose: ");
      e.printStackTrace();
      return new Pose2d();
    }
  }

  /**
   * @param x in meters
   * @param y in meters
   * @return a Pose2d from meters given.
   */
  public static Pose2d atMeters(double x, double y) {
    Distance dx = Meters.of(x);
    Distance dy = Meters.of(y);
    return new Pose2d(dx, dy, new Rotation2d());
  }

  /**
   * @param x in meters
   * @param y in meters
   * @param θ in degrees
   * @return a Pose2d from meters and rotation given.
   */
  public static Pose2d atMeters(double x, double y, double θ) {
    Distance dx = Meters.of(x);
    Distance dy = Meters.of(y);
    Rotation2d rot = Rotation2d.fromDegrees(θ);
    return new Pose2d(dx, dy, rot);
  }
}
