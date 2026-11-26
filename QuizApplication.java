import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Question {
    private final String question;
    private final String[] options;
    private final int correctIndex;
    Question(String question, String[] options, int correctIndex) {
        this.question=question; this.options=options; this.correctIndex=correctIndex;
    }
    String getQuestion(){return question;}
    String[] getOptions(){return options;}
    boolean isCorrect(int selected){return selected==correctIndex;}
}

public class QuizApplication extends JFrame {
    private final ArrayList<Question> questions = new ArrayList<>();
    private int index=0, score=0;
    private boolean answered=false;
    private final Color BG=new Color(12,18,38), PANEL=new Color(24,32,58), ACCENT=new Color(99,102,241),
        ACCENT2=new Color(56,189,248), WHITE=new Color(245,247,255), MUTED=new Color(166,177,205),
        GREEN=new Color(52,211,153), RED=new Color(248,113,113);

    public QuizApplication(){
        setTitle("QuizMaster | Java Knowledge Challenge");
        setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(850,600); setLocationRelativeTo(null);
        setResizable(false); loadQuestions(); showWelcome();
    }
    private void loadQuestions(){
        questions.add(new Question("Which keyword is used to create an object in Java?",new String[]{"class","new","this","static"},1));
        questions.add(new Question("Which concept allows a class to inherit properties from another class?",new String[]{"Encapsulation","Abstraction","Inheritance","Compilation"},2));
        questions.add(new Question("Which method is the entry point of a Java program?",new String[]{"start()","run()","main()","init()"},2));
        questions.add(new Question("Which data type stores a true or false value?",new String[]{"int","char","boolean","float"},2));
        questions.add(new Question("What is used to define a class in Java?",new String[]{"object","class","method","package"},1));
        questions.add(new Question("Which access modifier restricts access to within the same class?",new String[]{"public","protected","default","private"},3));
        questions.add(new Question("Which OOP concept hides implementation details?",new String[]{"Abstraction","Looping","Casting","Iteration"},0));
        questions.add(new Question("Which keyword is used to inherit a class in Java?",new String[]{"implements","extends","inherits","superclass"},1));
        questions.add(new Question("Which collection provides a resizable array?",new String[]{"ArrayList","Scanner","Thread","File"},0));
        questions.add(new Question("Which keyword refers to the current object?",new String[]{"super","self","this","current"},2));
    }
    private JPanel root(){ JPanel p=new JPanel(new BorderLayout()); p.setBackground(BG); p.setBorder(new EmptyBorder(28,38,28,38)); return p; }
    private JLabel label(String s,int size,Color c,boolean bold){ JLabel l=new JLabel(s); l.setFont(new Font("Segoe UI",bold?Font.BOLD:Font.PLAIN,size)); l.setForeground(c); return l; }
    private JButton btn(String s){ JButton b=new JButton(s); b.setFont(new Font("Segoe UI",Font.BOLD,15)); b.setForeground(Color.WHITE); b.setBackground(ACCENT); b.setFocusPainted(false); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); b.setBorder(new EmptyBorder(13,25,13,25)); b.setOpaque(true); b.setBorderPainted(false); return b; }
    private JPanel card(){ JPanel c=new JPanel(); c.setBackground(PANEL); c.setLayout(new BoxLayout(c,BoxLayout.Y_AXIS)); c.setBorder(new CompoundBorder(new LineBorder(new Color(48,60,92),1,true),new EmptyBorder(32,40,32,40))); return c; }
    private void setRoot(JPanel p){setContentPane(p); revalidate(); repaint();}
    private void showWelcome(){
        JPanel r=root(); JPanel center=new JPanel(new GridBagLayout()); center.setOpaque(false);
        JPanel c=card(); c.setPreferredSize(new Dimension(650,420));
        JLabel logo=label("✦ QUIZMASTER",32,WHITE,true); logo.setAlignmentX(CENTER_ALIGNMENT);
        JLabel tagline=label("JAVA KNOWLEDGE CHALLENGE",13,ACCENT2,true); tagline.setAlignmentX(CENTER_ALIGNMENT);
        JLabel desc=label("Sharpen your Java & OOP skills one question at a time.",16,MUTED,false); desc.setAlignmentX(CENTER_ALIGNMENT);
        JPanel stats=new JPanel(new FlowLayout(FlowLayout.CENTER,18,8)); stats.setOpaque(false);
        stats.add(pill("10 QUESTIONS")); stats.add(pill("4 OPTIONS")); stats.add(pill("INSTANT SCORE"));
        JButton start=btn("START QUIZ  →"); start.setAlignmentX(CENTER_ALIGNMENT); start.addActionListener(e->{index=0;score=0;showQuestion();});
        c.add(Box.createVerticalGlue()); c.add(logo); c.add(Box.createRigidArea(new Dimension(0,12))); c.add(tagline);
        c.add(Box.createRigidArea(new Dimension(0,22))); c.add(desc); c.add(Box.createRigidArea(new Dimension(0,22))); c.add(stats);
        c.add(Box.createRigidArea(new Dimension(0,28))); c.add(start); c.add(Box.createVerticalGlue());
        center.add(c); r.add(center,BorderLayout.CENTER);
        JPanel footer=new JPanel(new FlowLayout(FlowLayout.CENTER)); footer.setOpaque(false); footer.add(label("OOP GUI APPLICATION  •  BUILT WITH JAVA SWING",11,MUTED,false)); r.add(footer,BorderLayout.SOUTH);
        setRoot(r);
    }
    private JLabel pill(String text){ JLabel l=label(text,11,ACCENT2,true); l.setBorder(new CompoundBorder(new LineBorder(new Color(55,75,120),1,true),new EmptyBorder(8,12,8,12))); return l; }
    private void showQuestion(){
        answered=false; Question q=questions.get(index); JPanel r=root();
        JPanel top=new JPanel(new BorderLayout()); top.setOpaque(false);
        top.add(label("✦ QUIZMASTER",18,WHITE,true),BorderLayout.WEST);
        top.add(label("JAVA / OOP",12,ACCENT2,true),BorderLayout.EAST); r.add(top,BorderLayout.NORTH);
        JPanel center=new JPanel(new GridBagLayout()); center.setOpaque(false); JPanel c=card(); c.setPreferredSize(new Dimension(690,430));
        JLabel progress=label("QUESTION "+String.format("%02d",index+1)+"  /  "+questions.size(),12,ACCENT2,true); progress.setAlignmentX(Component.LEFT_ALIGNMENT);
        JProgressBar bar=new JProgressBar(0,questions.size()); bar.setValue(index+1); bar.setStringPainted(false); bar.setForeground(ACCENT); bar.setBackground(new Color(45,55,82)); bar.setPreferredSize(new Dimension(590,9));
        JLabel qlabel=label("<html><div style='width:570px'>"+q.getQuestion()+"</div></html>",23,WHITE,true); qlabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        c.add(progress); c.add(Box.createRigidArea(new Dimension(0,10))); c.add(bar); c.add(Box.createRigidArea(new Dimension(0,26))); c.add(qlabel); c.add(Box.createRigidArea(new Dimension(0,22)));
        ButtonGroup g=new ButtonGroup(); JRadioButton[] radios=new JRadioButton[4];
        for(int i=0;i<4;i++){
            radios[i]=new JRadioButton(q.getOptions()[i]); radios[i].setFont(new Font("Segoe UI",Font.PLAIN,16)); radios[i].setForeground(WHITE); radios[i].setBackground(PANEL);
            radios[i].setOpaque(true); radios[i].setBorder(new CompoundBorder(new LineBorder(new Color(48,60,92),1,true),new EmptyBorder(10,14,10,14)));
            radios[i].setAlignmentX(Component.LEFT_ALIGNMENT); g.add(radios[i]); c.add(radios[i]); c.add(Box.createRigidArea(new Dimension(0,8)));
        }
        JLabel feedback=label(" ",14,MUTED,true); feedback.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton next=btn(index==questions.size()-1?"FINISH  →":"NEXT QUESTION  →"); next.setAlignmentX(Component.RIGHT_ALIGNMENT);
        next.addActionListener(e->{if(!answered){
            int sel=-1; for(int i=0;i<4;i++)if(radios[i].isSelected())sel=i;
            if(sel==-1){feedback.setForeground(RED);feedback.setText("Please select an option to continue.");return;}
            answered=true; if(q.isCorrect(sel)){score++;feedback.setForeground(GREEN);feedback.setText("✓  Correct! Well done.");}else{feedback.setForeground(RED);feedback.setText("✕  Not quite. Keep going!");}
            for(JRadioButton rb:radios)rb.setEnabled(false); next.setText(index==questions.size()-1?"SHOW RESULTS  →":"CONTINUE  →");
        }else{index++;if(index>=questions.size())showResult();else showQuestion();}});
        c.add(Box.createRigidArea(new Dimension(0,10))); c.add(feedback); c.add(Box.createRigidArea(new Dimension(0,12))); c.add(next);
        center.add(c); r.add(center,BorderLayout.CENTER);
        setRoot(r);
    }
    private void showResult(){
        JPanel r=root(); JPanel center=new JPanel(new GridBagLayout()); center.setOpaque(false); JPanel c=card(); c.setPreferredSize(new Dimension(650,420));
        double pct=score*100.0/questions.size(); JLabel icon=label("✦",42,ACCENT2,true);icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel done=label("QUIZ COMPLETED",28,WHITE,true);done.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel scoreText=label(score+" / "+questions.size(),48,ACCENT2,true);scoreText.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel percentage=label(String.format("%.0f%% SCORE",pct),16,MUTED,true);percentage.setAlignmentX(Component.CENTER_ALIGNMENT);
        String remark=pct>=80?"Outstanding! You're a Java star.":pct>=50?"Good work! Keep practising.":"Keep learning — your next attempt will be better!";
        JLabel msg=label(remark,16,WHITE,false);msg.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton again=btn("PLAY AGAIN  ↻");again.setAlignmentX(Component.CENTER_ALIGNMENT);again.addActionListener(e->showWelcome());
        c.add(Box.createVerticalGlue());c.add(icon);c.add(Box.createRigidArea(new Dimension(0,10)));c.add(done);c.add(Box.createRigidArea(new Dimension(0,20)));
        c.add(scoreText);c.add(percentage);c.add(Box.createRigidArea(new Dimension(0,22)));c.add(msg);c.add(Box.createRigidArea(new Dimension(0,30)));c.add(again);c.add(Box.createVerticalGlue());
        center.add(c);r.add(center,BorderLayout.CENTER);setRoot(r);
    }
    public static void main(String[] args){SwingUtilities.invokeLater(()->new QuizApplication().setVisible(true));}
}
