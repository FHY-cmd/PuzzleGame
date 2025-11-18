import javax.swing.*;

public class Login extends JFrame {
    //登录界面
    public Login(){
        //设置界面宽高
        this.setSize(488,430);

        //设置界面标题
        this.setTitle("登录");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);

        //让界面显示出来(建议放最后)
        this.setVisible(true);

    }
}
