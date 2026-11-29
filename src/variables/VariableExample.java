
/*
 * LeetCode: Rectangle Overlap
 *
 * Intuition:
 * Two rectangles overlap only when they share
 * positive width and positive height.
 *
 * Rectangle format:
 * [x1, y1, x2, y2]
 *
 * (x1, y1) -> Bottom-left corner
 * (x2, y2) -> Top-right corner
 */

class Solution {

    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {

        // Extract coordinates of the first rectangle
        int x1 = rec1[0];
        int y1 = rec1[1];
        int x2 = rec1[2];
        int y2 = rec1[3];

        // Extract coordinates of the second rectangle
        int a1 = rec2[0];
        int b1 = rec2[1];
        int a2 = rec2[2];
        int b2 = rec2[3];

        /*
         * STEP 1: Calculate horizontal intersection.
         *
         * The common region starts at the larger
         * left boundary and ends at the smaller
         * right boundary.
         */

        int commonLeft = Math.max(x1, a1);
        int commonRight = Math.min(x2, a2);

        int width = commonRight - commonLeft;

        // Positive width indicates horizontal overlap
        boolean hasWidth = width > 0;

        /*
         * STEP 2: Calculate vertical intersection.
         *
         * The common region starts at the higher
         * bottom boundary and ends at the lower
         * top boundary.
         */

        int commonBottom = Math.max(y1, b1);
        int commonTop = Math.min(y2, b2);

        int height = commonTop - commonBottom;

        // Positive height indicates vertical overlap
        boolean hasHeight = height > 0;

        /*
         * STEP 3: Check both dimensions.
         *
         * Edge and corner touching are not considered
         * overlapping because width or height is zero.
         */

        return hasWidth && hasHeight;
    }
}

/*
 * DRY RUN
 *
 * Input:
 * rec1 = [0, 0, 2, 2]
 * rec2 = [1, 1, 3, 3]
 *
 * Horizontal:
 * commonLeft  = max(0, 1) = 1
 * commonRight = min(2, 3) = 2
 * width       = 2 - 1 = 1
 *
 * Vertical:
 * commonBottom = max(0, 1) = 1
 * commonTop    = min(2, 3) = 2
 * height       = 2 - 1 = 1
 *
 * Both width and height are positive.
 *
 * Output: true
 *
 *
 * EDGE CASES
 *
 * 1. Completely separated rectangles -> false
 * 2. Touching at an edge             -> false
 * 3. Touching at a corner            -> false
 * 4. One rectangle inside another    -> true
 * 5. Identical rectangles            -> true
 *
 *
 * ALTERNATIVE APPROACH: CHECK SEPARATION
 *
 * Instead of calculating the intersection,
 * check whether the rectangles are separated.
 */

class AlternativeSolution {

    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {

        // Check whether any separating condition exists
        boolean separated =
                rec1[2] <= rec2[0] ||  // First is left of second
                rec2[2] <= rec1[0] ||  // Second is left of first
                rec1[3] <= rec2[1] ||  // First is below second
                rec2[3] <= rec1[1];    // Second is below first

        return !separated;
    }
}

/*
 * COMPLEXITY ANALYSIS
 *
 * Intersection Approach:
 * Time Complexity:  O(1)
 * Space Complexity: O(1)
 *
 * Separation Approach:
 * Time Complexity:  O(1)
 * Space Complexity: O(1)
 *
 *
 * IMPORTANT CONCEPTS
 *
 * 1. Math.max() finds the larger starting boundary.
 * 2. Math.min() finds the smaller ending boundary.
 * 3. Both width and height must be positive.
 * 4. Strict inequality excludes edge and corner contact.
 *
 *
 * APPLICATIONS
 *
 * - Collision detection in games
 * - Computer graphics
 * - UI element intersection
 * - Bounding box intersection
 * - Interval overlap problems
 */
