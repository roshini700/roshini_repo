interface Area
{
  double PI=3.1415;
  double calculate(double r);
}

class circle implements Area
{
  public double calculate(double r)
  {
    return PI*r*r;
  }
}

class interdemo
{
  public static void main(String args[])
  {
    circle c=new circle();
	double res=c.calculate(2.5);
	System.out.println("Area of the circle= "+res);
  }
}