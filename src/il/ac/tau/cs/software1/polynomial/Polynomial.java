package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;
	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coefficients=new double[0];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		this.coefficients=new double[coefficients.length];
		for (int i=0;i<coefficients.length;i++){
			this.coefficients[i]=coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		for (int i=this.coefficients.length-1;i>=0;i--){
			if (this.coefficients[i]!=0){
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		if (n>=this.coefficients.length){return 0.0;}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n<this.coefficients.length){
			this.coefficients[n]=c;
		}
		else{
			double[] temp = new double[n+1];
			for(int i=0; i<this.coefficients.length; i++){
				temp[i]=this.coefficients[i];
			}
			temp[n]=c;
			this.coefficients=temp;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		int maxDegree=Math.max(this.getDegree(),polynomial.getDegree());
		double[] sum= new double[maxDegree + 1];
		for (int i=0;i<sum.length;i++){
			sum[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		double[] multiplied = new double[this.getDegree()+1];
		for (int i=0;i<multiplied.length;i++){
			multiplied[i]=(this.getCoefficient(i)*a);
		}
		return new Polynomial(multiplied);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double sum=0.0;
		for(int i=0; i<=this.getDegree() ;i++){
			sum+=this.getCoefficient(i)*Math.pow(x,i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		if (this.getDegree()==0){
			return new Polynomial();
		}
		double[] derivative=new double[this.getDegree()];
		for(int i=0; i<derivative.length;i++){
			derivative[i]=this.getCoefficient(i+1)*(i+1);
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial firstDerivative= this.getFirstDerivation();
		Polynomial secondDerivative= firstDerivative.getFirstDerivation();
		if (firstDerivative.computePolynomial(x) == 0 && secondDerivative.computePolynomial(x)!= 0){
			return true;
		}
		return false;
	}
}
