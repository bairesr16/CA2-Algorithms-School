/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ie.cctdublin.musicschoolca2;
import controller.MusicSchoolController;


/**
 *
 * @author sara_
 */
public class MusicSchoolCA2 {

    public static void main(String[] args) {
        MusicSchoolController controller = new MusicSchoolController("Applicants_Form.txt");
        controller.start();
    }
}
