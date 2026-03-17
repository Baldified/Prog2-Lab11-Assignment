package Question1;

class Baseball extends Ball{
    public Baseball(String brandName) {
        super(brandName);
        this.brandName = brandName;
    }

    @Override
    public void toss() {
        System.out.println("Bang!");
    }

    @Override
    public void bounce() {
        System.out.println("Bong!");
    }
}
