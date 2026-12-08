public class ZonasiFactory extends JalurSeleksiFactory {
    @Override
    public JalurSeleksi buatStrategi() {
        return new SeleksiZonasi();
    }
}
