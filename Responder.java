import java.util.Random;
import java.util.HashMap;

public class Responder
{
    Random answerNum;
    private String[] answers;
    private HashMap<String, Integer> keywords;
    int allAnswers = 21;
    
    
    public Responder(){
        answers();
        keywordlist();
    }

    public String generateResponse(String input){
        answerNum = new Random();
        int ai = 0;
        int lastAnswer = 0;
        boolean match = false;
        
        String[] splitInput = input.split("[^a-zA-Z]");
        
        for(int i = 0; i < splitInput.length && !match; i++){
            if(keywords.containsKey(splitInput[i].toLowerCase())){
                match = true;
                ai = keywords.get(splitInput[i].toLowerCase());
            }
        }
        
        if(!match){        
            while(ai == lastAnswer){
                ai = answerNum.nextInt(10);
            }
        }
                
        lastAnswer = ai;
        return answers[ai];
    }
    
    private void answers(){
                
        answers = new String[allAnswers];
        
        answers[0] = "Sudah cek portal akademik? Biasanya informasinya ada di sana.";
        answers[1] = "Coba hubungi dosen wali, biasanya mereka bisa membantu.";
        answers[2] = "Pastikan FRS kamu sudah disetujui ya.";
        answers[3] = "Coba refresh laman FRS dan coba lagi.";
        answers[4] = "Jika kelas penuh, coba cari kelas paralel lain.";
        answers[5] = "Pastikan jumlah SKS tidak melebihi batas semester.";
        answers[6] = "Silakan cek prasyarat mata kuliah tersebut dulu ya.";
        answers[7] = "Kamu bisa tanyakan ke bagian akademik jika masih bingung.";
        answers[8] = "Jika muncul 'jadwal bentrok', coba pilih jam yang berbeda.";
        answers[9] = "Sudah ambil mata kuliah dasar? Jangan lupa urutannya!";
        
        answers[10] = "Untuk masalah FRS, coba hubungi dosen wali.";
        answers[11] = "Mata kuliah ini biasanya butuh prasyarat tertentu.";
        answers[12] = "Jika dosen belum membuka kelas, tunggu pengumuman resmi.";
        answers[13] = "Kelas penuh? Coba tunggu ada mahasiswa yang batal.";
        answers[14] = "Jadwal bentrok, coba cek kelas lain.";
        answers[15] = "SKS kamu mungkin kurang untuk mengambil mata kuliah itu.";
        answers[16] = "Pastikan kamu sudah lulus mata kuliah prasyaratnya.";
        answers[17] = "Kesalahan sistem? Coba login ulang.";
        answers[18] = "Coba tanyakan ke admin akademik fakultas.";
        answers[19] = "Mungkin server sedang penuh, coba beberapa menit lagi.";
        answers[20] = "Gunakan fitur pencarian mata kuliah untuk mempermudah.";
    }
    
    private void keywordlist(){
        keywords = new HashMap<String, Integer>();
        
        keywords.put("frs", 10);
        keywords.put("mata", 11);
        keywords.put("kuliah", 11);
        keywords.put("dosen", 12);
        keywords.put("kelas", 13);
        keywords.put("penuh", 13);
        keywords.put("jadwal", 14);
        keywords.put("sks", 15);
        keywords.put("prasyarat", 16);
        keywords.put("error", 17);
        keywords.put("sistem", 17);
        keywords.put("admin", 18);
        keywords.put("server", 19);
        keywords.put("cari", 20);
        keywords.put("problem", 2); 
    }
}
