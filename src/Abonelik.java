public interface Abonelik 
{
    int aylik();
    int yillik();
    String getTip();
}

class Binek implements Abonelik 
{
    @Override
    public int aylik() 
    {
        return 100;
    }

    @Override
    public int yillik() 
    {
        return 1000;
    }

    @Override
    public String getTip() 
    {
        return "Binek Araç";
    }
}

class BuyukArac implements Abonelik 
{
    @Override
    public int aylik() 
    {
        return 150;
    }

    @Override
    public int yillik() 
    {
        return 1500;
    }

    @Override
    public String getTip() 
    {
        return "Büyük Araç";
    }
}
