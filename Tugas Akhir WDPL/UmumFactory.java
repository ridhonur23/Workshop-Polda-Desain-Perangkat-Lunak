public class UmumFactory extends JalurSeleksiFactory {
    @Override
    public JalurSeleksi buatStrategi() {
        return new SeleksiUmum();
    }
}
