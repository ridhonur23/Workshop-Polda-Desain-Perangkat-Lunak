public class PrestasiFactory extends JalurSeleksiFactory {
    @Override
    public JalurSeleksi buatStrategi() {
        return new SeleksiPrestasi();
    }
}
