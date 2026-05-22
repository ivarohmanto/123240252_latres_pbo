

package model;

public abstract class Peserta {
    protected int id;
    protected String name;
    protected String path;
    protected double writing;
    protected double coding;
    protected double interview;

    public Peserta() {}

    public Peserta(int id, String name, String path, double writing, double coding, double interview) {
        this.id        = id;
        this.name      = name;
        this.path      = path;
        this.writing   = writing;
        this.coding    = coding;
        this.interview = interview;
    }

    // Getters & Setters
    public int getId()                  { return id; }
    public void setId(int id)           { this.id = id; }
    public String getName()             { return name; }
    public void setName(String name)    { this.name = name; }
    public String getPath()             { return path; }
    public void setPath(String path)    { this.path = path; }
    public double getWriting()              { return writing; }
    public void setWriting(double writing)  { this.writing = writing; }
    public double getCoding()               { return coding; }
    public void setCoding(double coding)    { this.coding = coding; }
    public double getInterview()                { return interview; }
    public void setInterview(double interview)   { this.interview = interview; }

    // Abstract methods
    public abstract double hitungScore();
    public abstract String getStatus();
}
