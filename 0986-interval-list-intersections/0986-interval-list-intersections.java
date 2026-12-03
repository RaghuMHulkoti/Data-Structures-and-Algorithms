class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        Arrays.sort(firstList, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(secondList, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> res = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < firstList.length && j < secondList.length) {

            int start1 = firstList[i][0];
            int end1 = firstList[i][1];

            int start2 = secondList[j][0];
            int end2 = secondList[j][1];

            if (start2 >= start1 && start2 <= end1) {
                int s = Math.max(start1, start2);
                int e = Math.min(end1, end2);
                res.add(new int[] { s, e });
            } else if (start2 <= start1 && end2 >= start1) {
                int s = Math.max(start1, start2);
                int e = Math.min(end1, end2);
                res.add(new int[] { s, e });
            }

            if (end2 <= end1) {
                j++;
            } else {
                i++;
            }

        }
        return res.toArray(new int[res.size()][]);

    }
}