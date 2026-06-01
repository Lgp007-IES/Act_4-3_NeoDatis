package interfaz;

import org.neodatis.odb.ODB;

import logica.Excepciones.NumDepartDuplicado;

public interface Interfazdep {

	void Insertardep(ODB odb) throws NumDepartDuplicado;

	void borrardep(ODB odb);

	void consultardep(ODB odb);

	void modificardep(ODB odb);

}