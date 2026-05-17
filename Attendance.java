/*
  Build: javac Attendance
  Run: java -ea Attendance
*/

import java.util.ArrayList;

public class Attendance {
    /* The students enrolled in a history course */
    private ArrayList<CourseRecord> historyList;
    /* The students enrolled in a math course */
    private ArrayList<CourseRecord> mathList;

    /**
     * Returns the number of students who are enrolled in both
     * the history course and the math course but have more
     * absences in the history course than the math course
     * Preconditions:
     * No student ID appears multiple times in historyList.
     * No student ID appears multiple times in mathList.
     * historyList and mathList do not contain any null elements.
     * Postcondition:
     * historyList and mathList are unchanged.
     */
    public int moreHistoryThanMathAbsences()
    {
        int count = 0;
        for(CourseRecord ch : historyList) {
            String hs = ch.getStudentID();
            int ha = ch.getAbsences();
            for(CourseRecord cm : mathList) {
                String ms = cm.getStudentID();
                int ma = cm.getAbsences();
                if(hs.equals(ms) && ha > ma)
                    count++;
            }
        }
        return count;
    }

    public Attendance(String[] hs, int[] ha, String[] ms, int[] ma) {
        assert hs.length == ha.length;
        assert ms.length == ma.length;

        historyList = new ArrayList<CourseRecord>();
        mathList = new ArrayList<CourseRecord>();
        for(int i = 0; i < hs.length; i++)
            historyList.add(new CourseRecord(hs[i], ha[i]));
        for(int i = 0; i < ms.length; i++)
            mathList.add(new CourseRecord(ms[i], ma[i]));
    }

    public static void main(String[] args) {
        String[] hs = {"rc29", "br98", "dr03", "ot32", "sq98", "ry00"};
        int[] ha = {1, 1, 2, 2, 3, 1};
        String[] ms = {"fr27", "sq98", "dr03", "dk12", "ot32", "js33", "ry00"};
        int[] ma = {2, 1, 2, 1, 1, 0 , 3};
        Attendance a = new Attendance(hs, ha, ms, ma);
        assert a.moreHistoryThanMathAbsences() == 2;
    }

    private class CourseRecord
    {

        private String sid;
        private int abs;

        /**
         * Returns a unique ID for the student associated with this
         * CourseRecord
         */
        public String getStudentID()
        {
            return sid;
        }

        /**
         * Returns a nonnegative integer representing the number of times the
         * student associated with this CourseRecord has been absent in the
         * course
         */
        public int getAbsences()
        {
            return abs;
        }

        public CourseRecord(String s, int a) {
            sid = s;
            abs = a;
        }

    }
}
