import java.util.ArrayList;
import java.util.Arrays;

/******************************************************************************
 *  FastCollinearPoints.java                          *** STUDENT FILE ***
 *
 *  Finds every maximal line segment that connects 4 or more points, using
 *  a sorting-based algorithm that is much faster than brute force.
 *
 *  THE IDEA
 *  Given a point p, decide whether p is part of a set of 4 or more
 *  collinear points:
 *    1. Think of p as the origin.
 *    2. For each other point q, find the slope it makes with p.
 *    3. Sort the other points by the slope they make with p.
 *    4. Check whether any 3 or more ADJACENT points in the sorted order
 *       have equal slopes with p. If so, those points together with p
 *       are collinear.
 *  Repeat for every point p.
 *
 *  REQUIREMENTS
 *  - Include each MAXIMAL line segment exactly once. If 5 points are on a
 *    segment in the order p -> q -> r -> s -> t, include either p -> t or
 *    t -> p (but not both), and do not include sub-segments such as p -> s
 *    or q -> t.
 *  - Unlike BruteCollinearPoints, the input MAY contain 5 or more
 *    collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data (return a copy).
 *
 *  PERFORMANCE
 *  - Time proportional to n^2 log n in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  HINT: Arrays.sort() is STABLE for arrays of objects. If you sort the
 *  points by natural order (compareTo) first, and then by slope, the points
 *  with equal slopes stay in natural order. That makes it easy to find a
 *  segment's endpoints and to avoid adding the same segment more than once.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class FastCollinearPoints {

    // TODO: add your instance variables here
    private Point[] points;

    /**
     * Finds all maximal line segments containing 4 or more points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    public FastCollinearPoints(Point[] points) {
        if(points == null){
            throw new IllegalArgumentException("points cannot be null!!!");
        }
        for(int i = 0 ; i < points.length; i++){
            if (points[i] == null) {
                throw new IllegalArgumentException("A Point in points cannot be null!");
            }
            for(int j = i + 1; j < points.length; j++) {
                if(points[j] == null){
                    throw new IllegalArgumentException("A Point in points cannot be null!");
                }
                if(points[i].slopeTo(points[j]) == Double.NEGATIVE_INFINITY){
                    throw new IllegalArgumentException("No two Points may be equal!!!");
                }
            }
        }
        this.points = points.clone();
        Arrays.sort(this.points);
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        int c = 0;
        for(int i = 0; i < points.length; i++) {
            Point[] sortedPoints = this.points.clone();
            Arrays.sort(sortedPoints, points[i].slopeOrder());
            //for(int r = 0; r < points.length; r++){
            //    System.out.println(points[i].slopeTo(sortedPoints[r]));
            //}
            int j = 1;
            while(j < points.length){
                double m = points[i].slopeTo(sortedPoints[j]);
                int  k = j + 1;
                while(k < points.length && points[i].slopeTo(sortedPoints[k]) == m){
                    k++;
                }
                if(k - j >= 3 && points[i].compareTo(sortedPoints[j]) < 0){
                    c++;
                }
                j = k;
            }
        }
        return c;
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        ArrayList<LineSegment> segments = new ArrayList<>();
        for(int i = 0; i < points.length; i++) {
            Point[] sortedPoints = this.points.clone();
            Arrays.sort(sortedPoints, points[i].slopeOrder());
            //for(int r = 0; r < points.length; r++){
            //    System.out.println(points[i].slopeTo(sortedPoints[r]));
            //}
            int j = 1;
            while(j < points.length){
                double m = points[i].slopeTo(sortedPoints[j]);
                int  k = j + 1;
                while(k < points.length && points[i].slopeTo(sortedPoints[k]) == m){
                    k++;
                }
                if(k - j >= 3 && points[i].compareTo(sortedPoints[j]) < 0){
                    segments.add(new LineSegment(points[i], sortedPoints[k - 1]));
                }
                j = k;
            }
        }
        return segments.toArray(new LineSegment[0]);
    }
}
