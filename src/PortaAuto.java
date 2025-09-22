public class PortaAuto
{
    private Sensor s;
    private Porta p;

    public PortaAuto (int idS, int idP)
    {
        this.s = new Sensor (idS);
        this.p = new Porta (idP);
    }
public void entreEmoperacao ()
{
    for(;;) //forever
    {
        if (this.s.isAtivado())
            {
                if (!this.p.isAberta())
                    this.p.abreSe();
            }
        else
        {
            if (this.p.isAberta())
                this.p.fechaSe();
        }

    }
}

public String toString ()
    {  return "sensor:  "+ this.toString()+
    "\nPorta.:  "+this.toString();
    }public boolean equals (Object obj)
{
    if (obj==this) return true;
    if (obj==null) return false;
    if (obj.getClass()!=this.getClass()) return false;

    PortaAuto pa = (PortaAuto)obj;
    if (!this.s.equals(pa.s))  || !this.p.equals(pa.p))
    return false;

return true;
}

public int hashcode ()
{
    int ret=1;
    ret=2*ret+this.s.hashcode();
    ret=2*ret+this.p.hashcode();
    if (ret<0) ret=-ret;
    return ret;
}
// nda foi dito sobre sensor e porta implementarem
    // clonabe, asim nao fizemos aq taopouco

}
