package pokeStadium;

import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Random;

public class PokeStadium {
    private JPanel mainPanel;
    private JButton pokemonAleatorio1;
    private JButton pokemonAleatorio2;
    private JTextField nombre2;
    private JTextField nombre1;
    private JTextField textID1;
    private JTextField textHP1;
    private JTextField textAtk1;
    private JTextField textDef1;
    private JTextField textSpeed1;
    private JButton FightButton;
    private JProgressBar progressBar1;
    private JTextField textID2;
    private JTextField textHP2;
    private JTextField textAtk2;
    private JTextField textDef2;
    private JTextField textSpeed2;
    private JProgressBar progressBar2;
    private JLabel Urlimagen1;
    private JLabel Urlimagen2;

    public PokeStadium() {

        pokemonAleatorio1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int aleatorio = generarPokemon();
                String pokemon = String.valueOf(aleatorio);
                extraerDatos(searchPokemon(pokemon), 1);

            }
        });
        pokemonAleatorio2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int aleatorio = generarPokemon();
                String pokemon = String.valueOf(aleatorio);
                extraerDatos(searchPokemon(pokemon), 2);
            }
        });
        nombre1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                if (e.getKeyCode() == KeyEvent.VK_ENTER){
                    String nombre = nombre1.getText();
                    extraerDatos(searchPokemon(nombre), 1);
                }
            }
        });
        nombre2.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                if (e.getKeyCode() == KeyEvent.VK_ENTER){
                    String nombre = nombre1.getText();
                    extraerDatos(searchPokemon(nombre), 2);
                }
            }
        });
        FightButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pelea();
            }
        });
    }

    public void setImagen(Pokemon pokemon, int jugador) throws MalformedURLException{
        // conexion con la imagen
        java.net.URL imagenURL = new java.net.URL(pokemon.getUrlimage());
        // obj para mostrar la imagen
        ImageIcon imagenIcon = new ImageIcon(imagenURL);
        // parametros
        Image image = imagenIcon.getImage().getScaledInstance(250,250, Image.SCALE_SMOOTH);
        if (jugador == 1){
            // imagen del pokemon 1
            Urlimagen1.setIcon(new ImageIcon(image));
            // se limpia el texto
            Urlimagen1.setText("");
        }
        else if (jugador == 2)
        {
            // imagen del pokemon 2
            Urlimagen2.setIcon(new ImageIcon(image));
            // se limpia el texto
            Urlimagen2.setText("");
        }
    }

    public void extraerDatos(Pokemon pokemon, int jugador){

        if (jugador == 1){
            textID1.setText(String.valueOf(pokemon.getId()));
            textHP1.setText(String.valueOf(pokemon.getHp()));
            textAtk1.setText(String.valueOf(pokemon.getAtk()));
            textDef1.setText(String.valueOf(pokemon.getDef()));
            textSpeed1.setText(String.valueOf(pokemon.getSpeed()));
            nombre1.setText((pokemon.getName()));
            progressBar1.setValue((pokemon.getHp()));
        }
        else if (jugador == 2){
            textID2.setText(String.valueOf(pokemon.getId()));
            textHP2.setText(String.valueOf(pokemon.getHp()));
            textAtk2.setText(String.valueOf(pokemon.getAtk()));
            textDef2.setText(String.valueOf(pokemon.getDef()));
            textSpeed2.setText(String.valueOf(pokemon.getSpeed()));
            nombre2.setText((pokemon.getName()));
            progressBar2.setValue((pokemon.getHp()));
        }

        try {
            setImagen(pokemon, jugador);
        } catch (MalformedURLException e){
            e.printStackTrace();
        }

    }

    public int generarPokemon(){
        Random random = new Random();
        int numero = random.nextInt(1000)+1;
        return numero;
    }

    public Pokemon searchPokemon(String namePokemon){
        try {
            String nombrePokemon = namePokemon;
            // cliente HTTP
            HttpClient client = HttpClient.newHttpClient();
            // solicitud
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://pokeapi.co/api/v2/pokemon/" + nombrePokemon))
                    .build();

            // ejecutamos la solicitud
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200){
                // Objeto JSON para acceder a los datos
                JSONObject json = new JSONObject(response.body());

                int id = json.getInt("id");
                String nombreP = json.getString("name");
                int hp = 0;
                int atk = 0;
                int def = 0;
                int speed = 0;
                String urlImagen = json.getJSONObject("sprites").getString("front_default");

                System.out.println("ID pokemon: "+json.getInt("id"));
                System.out.println("Nombre: "+json.getString("name"));
                System.out.println("Peso: "+json.getInt("weight"));
                System.out.println("Altura: "+json.getInt("height"));

                System.out.println("Habilidades:");
                //Accedenos al array de habilidades
                json.getJSONArray("abilities").forEach(ability ->
                {
                    //Accedenos al objeto habilidad donde esta nombre y Url
                    JSONObject abilityJson = (JSONObject) ability;
                    //Accedenos al objeto habilidad individual
                    JSONObject abilityinfo = abilityJson.getJSONObject("ability");
                    //Accedenos al nombre de la habilidad
                    System.out.println(abilityinfo.getString("name"));
                });

                System.out.println("Estadisticas:");
                //Accedenos al array de estadisticas
                JSONArray estadisticas = json.getJSONArray("stats");
                for (int i = 0; i < estadisticas.length(); i++)
                {
                    //Accedemos al objeto por medio de la iteracion del ciclo
                    JSONObject statJson = (JSONObject) estadisticas.get(i);
                    //seleccionamos el valor base
                    int base = statJson.getInt("base_stat");
                    //Seleccionamos el nombre contenido en el objeto stat
                    String nombre = statJson.getJSONObject("stat").getString("name");
                    //se imprime la estadistica
                    System.out.println(nombre + ": "+base);

                    if (i == 0)
                        hp = base;
                    else if (i == 1)
                        atk = base;
                    else if (i == 2)
                        def = base;
                    else if (i == 5)
                        speed = base;
                }

                //Accedemos al objeto sprites
                JSONObject imagen = json.getJSONObject("sprites");
                //seleccionamos la url de la imagen
                String url = imagen.getString("front_default");
                //imprimimos la url
                System.out.println("URL imagen: "+url);

                //accedemos al audio
                JSONObject audio = json.getJSONObject("cries");
                //seleeccionamos el url del audio
                String urlAudio = audio.getString("latest");
                //imprimimos el audio
                System.out.println("URL audio: "+urlAudio);

                Pokemon pokemon = new Pokemon(nombreP,urlImagen,hp,atk,def,speed,id);

                return pokemon;
            }

        }catch (IOException | InterruptedException e){
            e.printStackTrace();
        }
        return null;
    }

    public void pelea(){
        Pokemon pokemon1 = searchPokemon(nombre1.getText());
        Pokemon pokemon2 = searchPokemon(nombre2.getText());

        if (pokemon1 == null || pokemon2 == null){
            JOptionPane.showMessageDialog(mainPanel, "Seleccione ambos pokemones", "Error", JOptionPane.ERROR_MESSAGE);
            return;

        }

        final Pokemon[] atacante = new Pokemon[1];
        final Pokemon[] defensor = new Pokemon[1];
        if (pokemon1.getSpeed() >= pokemon2.getSpeed()){
            atacante[0] = pokemon1;
            defensor[0] = pokemon2;
        } else if (pokemon2.getSpeed() > pokemon1.getSpeed()){
            atacante[0] = pokemon2;
            defensor[0] = pokemon1;
        } else {
            atacante[0] = new Random().nextBoolean() ? pokemon1 : pokemon2;
            defensor[0] = (atacante[0] == pokemon1) ? pokemon2 : pokemon1;
        }

        new Thread(() -> {
            while (pokemon1.getHp() > 0 && pokemon2.getHp() > 0){
                int damage = calcularDanio(atacante[0], defensor[0]);
                defensor[0].setHp(Math.max(defensor[0].getHp() - damage, 0));

                SwingUtilities.invokeLater(() -> {
                    if (defensor[0] == pokemon1){
                        textHP1.setText(String.valueOf(pokemon1.getHp()));
                        progressBar1.setValue(pokemon1.getHp());
                    } else {
                        textHP2.setText(String.valueOf(pokemon2.getHp()));
                        progressBar2.setValue(pokemon2.getHp());
                    }
                });

                if (defensor[0].getHp() == 0){
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(mainPanel, atacante[0].getName() + " gana!",
                                "Fin de la pelea", JOptionPane.INFORMATION_MESSAGE);
                        FightButton.setEnabled(true);
                    });
                    break;
                }

                // Intercambiar roles
                Pokemon temp = atacante[0];
                atacante[0] = defensor[0];
                defensor[0] = temp;

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public int calcularDanio(Pokemon Atacante, Pokemon Defensor){
        double randomAtk = Math.random();
        double randomDef = Math.random();
        int damage = (int) ((Atacante.getAtk() * randomAtk - Defensor.getDef() * randomDef));
        return Math.max(damage, 0);
    }



    public static void main(String[] args) {
        JFrame frame = new JFrame("PokeStadium");
        frame.setContentPane(new PokeStadium().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(800, 800);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);
    }
}