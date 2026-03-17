package Question1;

class Football extends Ball{
    public Football(String brandName) {
        super(brandName);
        this.brandName = brandName;
    }

    @Override
    public void toss() {
        System.out.println("Brang!");
    }

    @Override
    public void bounce() {
        System.out.println("Brong!");
    }
}
