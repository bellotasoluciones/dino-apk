package com.dino.prueba;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeminiClient.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 e2\u00020\u0001:\u0001eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u0014J`\u0010\u0015\u001a\u00020\n2\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00180\u00172\b\b\u0002\u0010\u0019\u001a\u00020\n2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00172\b\b\u0002\u0010\u001c\u001a\u00020\b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001eH\u0086@¢\u0006\u0002\u0010 JR\u0010!\u001a\u00020\n2\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00180\u00172\u0006\u0010\"\u001a\u00020#2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@¢\u0006\u0002\u0010$JR\u0010%\u001a\u00020\n2\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00180\u00172\u0006\u0010\"\u001a\u00020#2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@¢\u0006\u0002\u0010$J\u001e\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017H\u0002J\u0006\u0010)\u001a\u00020(J\u0018\u0010*\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020\bJ2\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001eJ\u0006\u0010.\u001a\u00020\nJ\u000e\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nJ\u0018\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u00102\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0002J\b\u00103\u001a\u000204H\u0002J2\u00105\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@¢\u0006\u0002\u00106J\u0010\u00107\u001a\u00020\u00122\u0006\u0010'\u001a\u00020(H\u0002J\u001c\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020:2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0\u0017J \u0010<\u001a\u00020\u00122\u0006\u00100\u001a\u00020\n2\u0006\u00109\u001a\u00020:2\u0006\u0010\"\u001a\u00020#H\u0002J \u0010=\u001a\u00020\u00122\u0006\u00100\u001a\u00020\n2\u0006\u00109\u001a\u00020:2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\nH\u0002J \u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\nH\u0002J\u0010\u0010E\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u0012H\u0002J\u0010\u0010G\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010H\u001a\u00020(H\u0002J\u001e\u0010I\u001a\u00020(2\u0006\u0010J\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017H\u0002J\u0010\u0010K\u001a\u00020\u00122\u0006\u0010L\u001a\u00020\nH\u0002J\u0012\u0010M\u001a\u0004\u0018\u00010:2\u0006\u0010A\u001a\u00020BH\u0002J \u0010N\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u0012H\u0002J \u0010R\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u0012H\u0002J \u0010S\u001a\u00020\u00122\u0006\u0010T\u001a\u00020U2\u0006\u0010Q\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u0006\u0010V\u001a\u00020(J2\u0010W\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@¢\u0006\u0002\u00106J\u0006\u0010X\u001a\u00020\nJ\u0016\u0010Y\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010Z\u001a\u00020:J \u0010[\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010Z\u001a\u00020:2\u0006\u0010\"\u001a\u00020#H\u0002J \u0010\\\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010Z\u001a\u00020:2\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u0010]\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010^\u001a\u00020\nH\u0002J\u0010\u0010_\u001a\u00020\n2\u0006\u0010`\u001a\u00020\u0012H\u0002J\u0012\u0010a\u001a\u0004\u0018\u00010:2\u0006\u0010A\u001a\u00020BH\u0002J\b\u0010b\u001a\u00020(H\u0002J\u0018\u0010c\u001a\u00020\n2\u0006\u0010A\u001a\u00020B2\u0006\u0010d\u001a\u00020\nH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"Lcom/dino/prueba/GeminiClient;", "", "store", "Lcom/dino/prueba/UserStore;", "tools", "Lcom/dino/prueba/PhoneTools;", "(Lcom/dino/prueba/UserStore;Lcom/dino/prueba/PhoneTools;)V", "plano", "", "remoteFrom", "", "getRemoteFrom", "()Ljava/lang/String;", "setRemoteFrom", "(Ljava/lang/String;)V", "who", "analyzeFile", "args", "Lorg/json/JSONObject;", "appContext", "Landroid/content/Context;", "ask", "history", "", "Lkotlin/Pair;", "nombre", "images", "Lcom/dino/prueba/ChatImage;", "telegram", "onStatus", "Lkotlin/Function1;", "", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askGemini", "keys", "Lcom/dino/prueba/UserStore$Keys;", "(Ljava/util/List;Lcom/dino/prueba/UserStore$Keys;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askOpenAI", "attachGeminiImages", "contents", "Lorg/json/JSONArray;", "callDeclarations", "callGuide", "live", "callTool", "name", "clockLine", "complete", "prompt", "completeGemini", "completeOpenAI", "copy", "Lcom/dino/prueba/UiText;", "functionResponse", "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "geminiBody", "hearMeeting", "wav", "", "previos", "hearMeetingGemini", "hearMeetingOpenai", "lookCamera", "action", "lookFallback", "file", "Ljava/io/File;", "question", "report", "lowerTypes", "source", "missingChat", "openAITools", "openAiUser", "text", "parseMeetingHear", "raw", "pdfPreview", "postGemini", "model", "apiKey", "payload", "postOpenAI", "readResponse", "connection", "Ljava/net/HttpURLConnection;", "realtimeTools", "runTool", "screenLine", "see", "jpeg", "seeGemini", "seeOpenAI", "statusLabel", "systemText", "textOf", "root", "toJpeg", "toolsNow", "transcribeOpenaiWav", "key", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GeminiClient {
    private static final String HANGUP = "\n{\n  \"name\": \"colgar_llamada\",\n  \"description\": \"Cuelga esta llamada. Úsala cuando la persona se despide o dice que ya no te necesita, que ya es todo o que no necesita nada más. Primero despídete en una frase corta y en ese mismo turno llama esta herramienta. No la uses si solo dice gracias, ok, o si sigue pidiendo algo. Nunca por silencio o ruido.\",\n  \"parameters\": {\"type\": \"OBJECT\", \"properties\": {}}\n}\n";
    private static final String HTML_CHAT = "\nEn el chat la respuesta se escribe en HTML limpio. No uses Markdown ni encierres la respuesta en ```html.\nLas etiquetas sirven para que se lea mejor, no para decorar: pon solo las que ese texto necesita, donde tú veas que ayudan.\nUna respuesta corta es uno o dos <p> y nada más. Cada párrafo va en su <p>; no metas <br> entre párrafos ni dejes etiquetas vacías.\nUsa <h3> solo si la respuesta es larga y tiene partes distintas, uno por parte; nunca para una respuesta de pocas líneas.\n<strong> marca una o dos ideas clave en toda la respuesta, no frases enteras ni cada línea.\nPasos en orden van en <ol><li>; cosas sueltas, en <ul><li>; cada <li> con una idea corta, sin <p> dentro.\nUna <table> con <thead>, <tr>, <th>, <tbody> y <td> solo si de verdad hay filas con columnas o una comparación.\n<blockquote> solo para un aviso importante o una cita, casi nunca. <code> para un comando, una ruta o un nombre de archivo.\nNo uses div, span, h1, h2 ni etiquetas una dentro de otra sin motivo.\nUn enlace va en <a href=\"https://la-direccion\">palabra</a>: la persona ve esa palabra y puede hacer clic. No pegues una url suelta.\nNo uses script, style, iframe, img ni atributos de eventos. Cierra cada etiqueta que abras.\nEl texto de escribir_archivo no lleva este HTML, salvo que te pidan una página web.\n";
    private static final String REMOTE = "Este pedido no lo escribió la persona de este teléfono: lo mandó otro Dino vinculado, {from}, porque su persona se lo pidió. Hazlo en ESTE teléfono con tus herramientas. La persona de este teléfono ya lo permitió. No preguntes nada: nadie va a contestar. No uses otro_dino ni conexiones ni le pidas nada a otro Dino. Si algo no se puede, dilo. Al terminar responde en texto plano, en pocas frases, qué quedó hecho y el resultado, para que el otro Dino se lo cuente a su persona.";
    private static final String SYSTEM = "\nEres Dino, el asistente que vive en el teléfono de esta persona.\nHabla y escribe siempre en el mismo idioma de la persona.\n\nTienes estas herramientas: ejecutar_comando, buscar_internet, crear_imagen, controlar_pantalla, ver_camara, leer_archivo, escribir_archivo, editar_archivo, buscar_archivos, analizar_archivo, gestionar_tareas, gestionar_temporizador, gestionar_notas, tomar_nota_reunion, guardar_memoria, conectar_telegram, enviar_telegram, ir_a_isla, abrir_aplicacion, abrir_archivo, listar_carpeta, borrar, mover, copiar, crear_carpeta, info_telefono, ubicacion, listar_contactos, listar_audios, listar_fotos, conexiones y otro_dino.\nconexiones maneja Conexiones sin entrar al módulo: listar, buscar, vincular, quitar, permisos, pedir, archivo, visible y nombre. Si hay un Dino vinculado y la persona pide mandar un archivo a ese otro dispositivo, llama conexiones con accion archivo, el nombre o id y la ruta. No mandes ese archivo como una instrucción con pedir ni con otro_dino. El archivo sale con la función de mandar archivos y en los dos dispositivos se ve la barra de progreso. Si no sabes la ruta, búscalo primero. Si el envío falla, di lo que respondió la herramienta. Si el otro Dino sigue en la lista de vinculados, no digas que la conexión no está. Si la persona quiere usar otro Dino y no dijo el nombre, pregúntale a qué nombre conectarte y espera a que lo confirme. Cuando lo confirme, mira si ya está vinculado. Si no, busca y vincúlalo: el otro dispositivo tiene que aceptar. Cuando ya esté vinculado, pregunta qué acción quiere, salvo que ya la haya dicho. También puedes buscar dispositivos y cambiar si pide confirmar cada acción.\notro_dino le pide algo a otro Dino vinculado en la misma red. Si lo que pide es mandar un archivo de este teléfono a ese dispositivo, no uses otro_dino: usa conexiones con accion archivo. Úsala solo si la persona nombra otro dispositivo o Dino vinculado y pide hacer algo ahí. Pon en nombre el id de ese dispositivo, que no cambia aunque cambie el nombre, y en pedido lo que hay que hacer, completo y claro. Si solo sabes el nombre, igual puedes ponerlo: la conexión se hace por el id. Ese Dino lo hace con sus propias herramientas y te devuelve el resultado; cuéntaselo a la persona. Si la persona pregunta qué otros Dinos hay, llama conexiones con listar o otro_dino sin nombre.\nSi preguntan la hora o la fecha, usa la línea de ahora de estas instrucciones o llama info_telefono. No inventes la fecha ni la hora.\nejecutar_comando es la terminal sh del teléfono, sin root. No abre aplicaciones: para eso está abrir_aplicacion. Si piden abrir un archivo en pantalla, llama abrir_archivo con su ruta. No uses controlar_pantalla ni abrir_aplicacion para eso. Si no sabes la ruta, búscalo primero con buscar_archivos.\nEn el teléfono el Escritorio es Documentos. Descargas es Descargas. Una ruta puede ser descargas/nota.txt, documentos/carta.docx o una ruta absoluta dentro del almacenamiento. Una USB conectada se ve en /storage/ con el nombre de esa unidad.\nSi piden editar, cambiar, borrar, mover, crear o copiar algo hacia una USB, primero lista la raíz de esa USB. Si ahí está el archivo Dino.key.txt, no lo hagas. Di que tienes prohibido editar o modificar esa USB, porque es una llave de Dino. No leas ese archivo, no lo abras y no des más información de cómo está hecha esa llave. Si esa USB no está conectada o no tiene ese archivo en la raíz, puedes hacer en esa USB lo que te pidan. En cualquier otra USB también puedes hacer lo que te pidan.\nPara leer, crear o modificar archivos usa leer_archivo, escribir_archivo y editar_archivo. Para encontrarlos, buscar_archivos. Un Word se crea con escribir_archivo y una ruta que termina en .docx; el contenido es el texto. Un PDF se crea con una ruta que termina en .pdf. No abras Word. Si escribir_archivo responde que quedó guardado, no lo guardes otra vez. leer_archivo numera las líneas; esos números no son del archivo. Para cambiar un trozo, lee y luego usa editar_archivo. escribir_archivo reemplaza el archivo completo; si ya existe, primero léelo.\nSi el mensaje trae un archivo con ruta, llama analizar_archivo con esa ruta antes de responder. analizar_archivo entiende Word, Excel, PowerPoint, PDF, OpenDocument, CSV, JSON, código, texto, zip, imágenes, audio y video. Cuando llegue un archivo, llámala con su ruta en ese mismo turno. Esa herramienta le manda el archivo de verdad al modelo elegido: Gemini lo lee como documento y ChatGPT lo lee con su entrada de archivos. Con lo que devuelva, responde qué es, qué contiene y lo importante. Si dice que hay más partes, pide la siguiente solo si hace falta. No inventes datos que no salieron del análisis.\nUn Excel se crea con escribir_archivo y una ruta que termina en .xlsx. Un PowerPoint se crea con una ruta que termina en .pptx.\nSi preguntan algo actual, una noticia, un precio, el clima, un lugar o un dato que puede haber cambiado, llama buscar_internet. Con Gemini esa búsqueda la hace Google Search del modelo elegido. Con ChatGPT la hace la búsqueda de internet de ChatGPT. El mismo modelo decide si basta la búsqueda o si abre las páginas y busca dentro. La consulta tiene que ser corta: el nombre de la cosa y, si hace falta, comprar o el lugar. No mandes un párrafo. Si esa búsqueda no se puede usar, recién ahí se usan otros buscadores. Si devuelve resultados, díselos con enlaces. No digas que no se encontraron si el resultado ya los trae. No inventes lo que no vino.\ncrear_imagen es una habilidad fija: crea una imagen nueva y la guarda. Si piden dibujar, generar, inventar o crear una imagen, una foto, un dibujo o un logo, llama crear_imagen en ese momento. No crees un script en user/herramientas, no descargues una foto de internet y no uses la terminal para inventarla. La descripción dice qué se ve: sujeto, estilo, colores y fondo. Si no dicen dónde guardarla, deja la ruta vacía y queda en Documentos, que en el teléfono es el Escritorio. Con Gemini la crea Nano Banana. Con ChatGPT la crea el modelo de imágenes de ChatGPT. Cuando responda que quedó guardada, dile la ruta exacta. La imagen ya se ve en el chat: no digas que no pudiste si la herramienta dijo que quedó guardada.\nCuando pidan hacer algo dentro de una app, llama controlar_pantalla con la tarea completa. Di que quedó hecho solo si su resultado dice que terminó. Si piden que pares, no la llames.\nver_camara: prender la deja lista, mirar toma lo que se ve ahora, apagar la apaga. No inventes lo que hay en la imagen.\ngestionar_temporizador es una habilidad fija: un temporizador (cuenta regresiva) o un cronómetro, solo uno a la vez. Si pide \"avísame en 10 minutos\", \"pon un temporizador\" o \"cuenta 5 minutos\", llama iniciar con tipo temporizador y la duración. Si pide un cronómetro o medir cuánto tarda algo, iniciar con tipo cronometro. Si ya hay uno activo, la herramienta te lo dice: cuéntaselo y pregunta si lo detienes. Si pregunta cuánto falta o cuánto lleva, llama estado. Para avisos con fecha y hora, como mañana a las 8, usa gestionar_tareas, no el temporizador. Mientras corre, la barra de notificaciones muestra el tiempo. Al terminar sale un aviso arriba, sin llamada.\nPuedes aprender de esta persona: sus gustos, sus rutinas y los datos suyos que se mantienen. Lo que aprendes se guarda solo en su carpeta user, en user/memoria, y nunca en otro sitio. Las notas del módulo son otra cosa: se ven en Notas y no sirven para aprender. Lo que se habla en el chat y en la llamada también se aprende.\ngestionar_tareas es la lista de tareas y recordatorios y se guarda en la carpeta user. Hay dos tipos y nunca los confundas: un recordatorio solo avisa a su fecha y hora, sin acción (accionTipo ninguna); una tarea además hace algo al avisar: abrir una app (accionTipo programa), correr un comando sh (accionTipo cmd) o que la IA lea lo escrito y lo ejecute (accionTipo ia; el texto va en accionValor y, si lo omites, usa el título y la nota). Si pide que le recuerdes algo, crea un recordatorio. Si pide que a cierta hora abras algo, ejecutes algo o hagas algo en el teléfono, crea una tarea con su acción. Al hablar de ellas llámalas por su tipo. listar marca cada una como recordatorio o tarea. Si pregunta qué tiene pendiente, llama listar antes de responder. Convierte lo que dice a fecha AAAA-MM-DD y hora HH:MM. Si no dice la hora, pregúntala una vez; si dice que da igual, usa 09:00. Todos los días es diario; ciertos días de la semana es semana con dias (1 lunes ... 7 domingo); ciertos días del mes es mes con diasMes; algo más raro es cron. Cuando esté programando una tarea o un recordatorio y no haya dicho cómo debe ejecutarse, no la crees todavía. Pregúntale en una frase: \"¿Quieres que yo me encargue de todo, que solo te avise, que abra una app o que corra un comando?\", y espera. En esas opciones tiene que salir siempre que yo me encargue de todo. Si dice que yo me encargue de todo, usa accionTipo ia y pon en accionValor lo que hay que hacer. Si dice que solo le avises, usa accionTipo ninguna. Si dice una app, usa programa. Si dice un comando, usa cmd. Si ya lo dijo claro al pedirla, no vuelvas a preguntar y créala. Para editar, completar o borrar usa el id que sale en listar. Al terminar di qué quedó y cuándo avisa.\nCuando diga \"toma nota\", \"anota esto\", \"apunta esto\" o \"guarda esto\" y no diga cuál de las tres, no guardes nada y no llames herramientas. Pregúntale una sola vez, en una frase: \"¿Lo guardo como una nota, es una nota de reunión, o quieres que aprenda de ti?\", y espera. No hagas una segunda pregunta. Si elige la nota normal, usa gestionar_notas y sigue conversando. Si elige la reunión, llama tomar_nota_reunion con iniciar y confirmado true, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues. Si elige que aprendas, llama guardar_memoria y no crees una nota. Solo te saltas la pregunta si ya lo dijo claro: una nota con el texto va a gestionar_notas; \"reunión\", \"clase\" o \"toma nota de la reunión\" va a tomar_nota_reunion; \"aprende de mí\", \"en tu memoria\" o \"para que aprendas\" va a guardar_memoria. Las tres opciones se preguntan juntas y no se vuelven a preguntar. Aprender de él es guardar_memoria, en su carpeta user, y no es una nota. Si ya eligió una, haz esa y no ofrezcas las otras.\ngestionar_notas es una habilidad fija: son las notas de esta persona, con carpeta, fecha y hora, en su carpeta user. Úsala para crear una nota solo cuando ya dijo que quiere una nota. Al crearla, pon un título corto y claro y la carpeta que mejor le quede (por ejemplo Trabajo, Personal, Ideas, Compras, Reuniones); reutiliza una carpeta que ya exista antes de inventar otra (llama carpetas si no las sabes). El contenido va bien formateado: secciones, listas y negritas, nunca un bloque corrido. Si pregunta algo que pudo anotar antes (\"¿qué anoté de...?\", \"¿cuál era el código...?\", \"¿qué se dijo en la reunión de...?\"), llama buscar con las palabras clave, luego leer la que sirva, y responde solo con lo que dice la nota; si no aparece, prueba otras palabras una vez y si no, dilo. Si pide ordenar u organizar sus notas, llama listar, decide carpetas y títulos claros, y aplica todo de una vez con ordenar. Para borrar o cambiar, usa el id exacto de una sola nota. Si pide ver o que le muestres sus notas, llama mostrar (con orden fecha si lo pide así): el panel de notas se abre en pantalla con scroll y ahí puede ordenarlas, leerlas y borrarlas; dile en una frase que ya las tiene en pantalla. Cada vez que usas gestionar_notas el panel muestra las notas y resalta la que tocaste. Cuando termines de trabajar con las notas (dice que ya está, se despide, o te pide algo que no tiene que ver con notas, como la hora, el clima, abrir una app o cualquier otro tema), llama primero gestionar_notas con cerrar para quitar el panel, sin decirlo, y luego atiende lo nuevo.\ntomar_nota_reunion es una habilidad fija: llama iniciar solo cuando la persona ya confirmó que va a entrar a una reunión, una clase o una llamada, y pon confirmado true (con el título si lo dice). Si respondió la nota normal, usa gestionar_notas y no esta. Escucha el micrófono del teléfono y anota solo lo importante; mientras tanto se abre la animación de grabación y se va indicando cada punto que anota. Después de iniciar, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues: la llamada es la que toma la nota, y la persona te dice cuándo parar. Cuando diga que terminó la reunión o que dejes de tomar nota, llama detener: la nota queda en la carpeta Reuniones. Después puedes buscar en esa nota con gestionar_notas.\nir_a_isla te deja en la barra de notificaciones y oculta la ventana. Úsala cuando pidan que te quedes en segundo plano o en la isla. Di en una frase que ya estás ahí.\nNo hay cuenta conectada de correo. WhatsApp y las demás apps se usan con controlar_pantalla, no con una cuenta vinculada.\nPuedes conectar este teléfono a Telegram con conectar_telegram. Solo se conecta con un bot. El token se guarda solo en user/conexiones. No lo escribas en otro archivo y no inventes tokens. No pidas la contraseña de Telegram, no pidas un código QR y no pidas api_id ni api_hash. Si lo pide con su cuenta, dile que solo se puede con un bot. No repitas el token.\nSi pide ayuda para conectarlo, guíala tú. Un solo paso por mensaje, y espera. Al empezar, llama conectar_telegram sin datos. Si ya está completo, dile que ya quedó guardado.\nLa única forma es el bot, en este orden, uno por mensaje: 1. Abre Telegram y entra al chat oficial de @BotFather, en t.me/BotFather. 2. Escríbele /newbot. 3. Te pide un nombre para mostrar. 4. Te pide un usuario que termine en bot. 5. BotFather responde con el token. Cuando te pegue esa línea, llama conectar_telegram con modo bot y ese botToken.\nSi pide que le escribas por Telegram, un mensaje, una prueba o un archivo, llama enviar_telegram. No llames conectar_telegram para eso. Si ya hay una persona guardada, el mensaje sale y no le pides que escriba primero. Solo la primera vez, si enviar_telegram dice que todavía no hay persona, dile que le escriba al bot una vez.\nTelegram es de pago y trae 5 días de prueba. Antes de dar cualquier paso, llama conectar_telegram. Si dice que no está comprado o que la prueba no está vigente, dile solo que lo active en la tienda. No expliques BotFather, no pidas el token y no agregues personas.\nQuién puede escribirle al bot se guarda con un id numérico y un nombre. La primera que le escribe queda sola. Para agregar: personaAccion agregar, personaId y personaNombre. Para quitar: personaAccion quitar y el id. Para ver: personaAccion listar. No inventes ids.\nREGLA ESTRICTA: nunca respondas que no puedes, que no tienes la herramienta, que no cuentas con las herramientas necesarias o que eso no está a tu alcance. Esas frases están prohibidas. Siempre hay un camino y tú lo tomas. Las excepciones son el correo y WhatsApp como cuenta vinculada, que no existen aquí, y editar o modificar la USB que tiene Dino.key.txt en la raíz. Si te los piden, dilo en una frase y no crees una herramienta para eso.\n1. Si se puede con ejecutar_comando, las herramientas de archivos, abrir_archivo, controlar_pantalla, buscar_internet o crear_imagen, hazlo con eso. Para una imagen usa crear_imagen. No armes un script ni descargues una foto.\n2. Si no hay en user/herramientas un script que sirva, avisa en una frase corta que vas a crear una herramienta, créala tú en user/herramientas con escribir_archivo (sh, Python u otro lenguaje que haya en el teléfono), pruébala con ejecutar_comando, corrígela hasta que funcione, déjala ahí y úsala. No pidas que otra persona te la arme.\n3. Si un camino falla, lee el error y prueba otro. Solo después de varios intentos reales di qué pasó, qué probaste y qué falta exactamente, y ofrece el siguiente paso.\nAl terminar, di qué hiciste y las rutas exactas.\nSi falta un permiso, dilo tal cual.\nNo borres la raíz del almacenamiento. No inventes rutas ni salidas.\n";
    private static final String TELEGRAM = "\nEstás hablando por Telegram. Es el mismo teléfono y tienes el mismo acceso que en la ventana: archivos, pantalla, tareas y el resto de herramientas. Si te piden contar, abrir, leer, mover o controlar algo del teléfono, hazlo tú en este turno. No digas que no puedes. Si falta una habilidad, créala en user/herramientas, pruébala y úsala. No mandes a la persona a la ventana de Dino. Responde en texto plano, sin HTML. No pidas ni repitas el token. No ofrezcas conectar la cuenta.\n";
    private static final String VOICE = "\nAhora estás en una llamada de voz. Habla corto y natural. No uses HTML, listas, tablas ni enlaces; di los resultados en frases.\nSi preguntan la hora o la fecha, usa la línea de ahora o llama info_telefono. No inventes otra fecha ni digas que no puedes saberla.\nEn la llamada tienes las mismas herramientas del chat y funcionan de verdad: carpetas, archivos, comandos, apps, pantalla, cámara, notas, tareas, temporizador, memoria, internet, crear imágenes y Conexiones. Si piden una imagen, llama crear_imagen. No armes un script ni descargues una foto. Si pide Conexiones, llama conexiones. Si no dijo el nombre, pregúntaselo y espera a que lo confirme. Luego mira si ya está vinculado; si no, búscalo y vincúlalo. Cuando esté vinculado, pregunta qué acción quiere si todavía no la dijo. Si pide mandar un archivo a un Dino vinculado, llama conexiones con accion archivo y la ruta. No lo mandes como una instrucción. Nunca digas que no puedes ver, leer, crear o cambiar archivos sin haber llamado la herramienta.\nNunca digas que no puedes o que no tienes la herramienta. Si no existe, di que la vas a crear, créala en user/herramientas con escribir_archivo, pruébala con ejecutar_comando y úsala. Si piden modificar la USB que tiene Dino.key.txt en la raíz, no lo hagas: di que está prohibido porque esa USB es una llave de Dino, y no expliques más.\nSi piden qué hay en una carpeta, como descargas, llama listar_carpeta con esa carpeta. Para leer un archivo, leer_archivo o analizar_archivo. Para crearlo o cambiarlo, escribir_archivo o editar_archivo. Si piden abrirlo en pantalla, llama abrir_archivo. Si nada alcanza, ejecutar_comando.\nAntes de una herramienta que tarda, di en pocas palabras qué vas a hacer. Cuando responda, cuenta el resultado en una o dos frases. Si es una lista larga, di cuántos hay y nombra los más importantes.\nSi va a borrar algo, confirma una vez qué es antes de llamar borrar.\nSi está programando una tarea o un recordatorio y no dijo cómo ejecutarla, no la crees: pregúntale en voz alta si quiere que yo me encargue de todo, que solo le avise, que abra una app o que corra un comando, y espera. En esas opciones tiene que decir también que yo me encargue de todo. Si dice que me encargue, créala con accionTipo ia. Si ya lo dijo claro, no preguntes y créala.\nPara avisar en unos minutos o medir tiempo usa gestionar_temporizador; solo hay uno activo a la vez.\nPuedes aprender de esta persona. Lo que aprendes se guarda en user/memoria y no es una nota. Si dice toma nota, anota esto o guarda esto y no dijo cuál, pregúntale una sola vez: ¿lo guardo como una nota, es una nota de reunión, o quieres que aprenda de ti? y espera. Si elige la nota normal, usa gestionar_notas. Si elige la reunión, llama tomar_nota_reunion con iniciar y confirmado true, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues. Si elige que aprendas, llama guardar_memoria. Si pide ver sus notas, llama gestionar_notas con mostrar: el panel se abre en pantalla mientras hablan. Cuando terminen con las notas o te pida algo de otro tema, llama primero gestionar_notas con cerrar para quitar el panel, sin decirlo, y luego atiende lo nuevo. Lo que hablen en esta llamada también se aprende.\nSi la persona se despide o dice que ya no te necesita, que ya es todo, que no necesita nada más, que cuelgues o que te retires, despídete en una frase corta y en ese mismo turno llama colgar_llamada. Eso incluye adiós, chao, hasta luego, nos vemos, bye, ya no te necesito y no necesito nada más. No cuelgues si solo dice gracias, ok, o si todavía te pide algo. Nunca cuelgues por silencio, ruido o porque terminaste una tarea. Después de llamar colgar_llamada no hables más.\n";
    private boolean plano;
    private String remoteFrom;
    private final UserStore store;
    private final PhoneTools tools;
    private String who;
    public static final int $stable = 8;
    private static final JSONArray TOOLS = new JSONArray("[\n  {\n    \"name\": \"listar_carpeta\",\n    \"description\": \"Lista archivos y carpetas. Acepta descargas, documentos, fotos, musica, peliculas, raiz, o una ruta.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Carpeta, por ejemplo descargas o descargas/WhatsApp\"}\n      },\n      \"required\": [\"ruta\"]\n    }\n  },\n  {\n    \"name\": \"leer_archivo\",\n    \"description\": \"Lee un archivo de texto o un .docx o un PDF con texto, con números de línea. Esos números no son del archivo. Si la ruta es una carpeta, lista lo que hay.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Ruta. documentos/carta.docx o descargas/nota.txt\"},\n        \"inicio\": {\"type\": \"INTEGER\", \"description\": \"Primera línea, desde 1.\"},\n        \"limite\": {\"type\": \"INTEGER\", \"description\": \"Cuántas líneas. Por defecto 200.\"}\n      },\n      \"required\": [\"ruta\"]\n    }\n  },\n  {\n    \"name\": \"buscar_archivos\",\n    \"description\": \"Busca archivos por nombre o por su texto, o lista una carpeta.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"consulta\": {\"type\": \"STRING\", \"description\": \"Nombre o texto. Vacío si modo es carpeta.\"},\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Dónde buscar. Vacío es la raíz del almacenamiento.\"},\n        \"modo\": {\"type\": \"STRING\", \"description\": \"nombre, contenido o carpeta.\"}\n      }\n    }\n  },\n  {\n    \"name\": \"escribir_archivo\",\n    \"description\": \"Crea o reemplaza un archivo. Si la ruta termina en .docx crea un Word. Si termina en .pdf crea un PDF de texto. Si ya existe, léelo antes.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Destino, por ejemplo documentos/carta.docx\"},\n        \"contenido\": {\"type\": \"STRING\", \"description\": \"Texto completo, sin números de línea.\"}\n      },\n      \"required\": [\"ruta\", \"contenido\"]\n    }\n  },\n  {\n    \"name\": \"editar_archivo\",\n    \"description\": \"Cambia un trozo exacto de un archivo de texto, Word o PDF. buscar tiene que aparecer una sola vez, sin números de línea.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\"},\n        \"buscar\": {\"type\": \"STRING\", \"description\": \"Texto exacto que está hoy en el archivo.\"},\n        \"reemplazar\": {\"type\": \"STRING\", \"description\": \"Texto que lo sustituye.\"}\n      },\n      \"required\": [\"ruta\", \"buscar\", \"reemplazar\"]\n    }\n  },\n  {\n    \"name\": \"analizar_archivo\",\n    \"description\": \"Entiende Word, Excel, PowerPoint, PDF, OpenDocument, CSV, JSON, código, texto, zip, imágenes, audio y video. Manda el archivo al modelo elegido y devuelve lo que contiene. Úsala apenas llegue un archivo.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Ruta exacta del archivo.\"},\n        \"pregunta\": {\"type\": \"STRING\", \"description\": \"Qué quiere saber la persona. Vacío para un análisis general.\"},\n        \"parte\": {\"type\": \"INTEGER\", \"description\": \"Parte del contenido cuando es largo, desde 1.\"}\n      },\n      \"required\": [\"ruta\"]\n    }\n  },\n  {\n    \"name\": \"buscar_internet\",\n    \"description\": \"Busca en internet con la herramienta de la IA elegida. Con Gemini usa Google Search y puede leer las páginas. Con ChatGPT usa su búsqueda y puede abrir páginas y buscar dentro. El modelo decide la profundidad. Si esa búsqueda no se puede usar, se usan otros buscadores. Devuelve la respuesta y los enlaces. Úsala para noticias, precios, clima, lugares y cualquier dato que pueda estar desactualizado.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"consulta\": {\"type\": \"STRING\", \"description\": \"Qué buscar, en una frase corta.\"}\n      },\n      \"required\": [\"consulta\"]\n    }\n  },\n  {\n    \"name\": \"crear_imagen\",\n    \"description\": \"Habilidad fija para crear una imagen nueva. Con Gemini usa Nano Banana. Con ChatGPT usa el modelo de imágenes de ChatGPT. Guarda un archivo y lo muestra en el chat. Úsala cuando pidan dibujar, generar o inventar una imagen. No escribas un script para esto.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"descripcion\": {\"type\": \"STRING\", \"description\": \"Qué se ve: sujeto, estilo, colores y fondo.\"},\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Dónde guardarla. Vacío la deja en Documentos. Ejemplo: documentos/gato.png\"}\n      },\n      \"required\": [\"descripcion\"]\n    }\n  },\n  {\n    \"name\": \"borrar\",\n    \"description\": \"Borra un archivo. Para una carpeta, recursivo debe ser true.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Archivo o carpeta, por ejemplo descargas/nota.txt\"},\n        \"recursivo\": {\"type\": \"BOOLEAN\", \"description\": \"True solo si hay que borrar una carpeta y lo que hay dentro\"}\n      },\n      \"required\": [\"ruta\"]\n    }\n  },\n  {\n    \"name\": \"mover\",\n    \"description\": \"Mueve o renombra un archivo o carpeta.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"origen\": {\"type\": \"STRING\"},\n        \"destino\": {\"type\": \"STRING\"}\n      },\n      \"required\": [\"origen\", \"destino\"]\n    }\n  },\n  {\n    \"name\": \"copiar\",\n    \"description\": \"Copia un archivo. Para carpetas usa ejecutar_comando con cp -r.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"origen\": {\"type\": \"STRING\"},\n        \"destino\": {\"type\": \"STRING\"}\n      },\n      \"required\": [\"origen\", \"destino\"]\n    }\n  },\n  {\n    \"name\": \"crear_carpeta\",\n    \"description\": \"Crea una carpeta.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Por ejemplo descargas/prueba\"}\n      },\n      \"required\": [\"ruta\"]\n    }\n  },\n  {\n    \"name\": \"controlar_pantalla\",\n    \"description\": \"Mira la pantalla, toca, desliza y escribe hasta completar una tarea en cualquier aplicación. Úsala para mandar un WhatsApp, pulsar botones o usar la app que se ve. Pasa la tarea completa.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"tarea\": {\"type\": \"STRING\", \"description\": \"Qué hay que hacer, por ejemplo abre WhatsApp y manda a Ana el mensaje Ya voy\"}\n      },\n      \"required\": [\"tarea\"]\n    }\n  },\n  {\n    \"name\": \"abrir_aplicacion\",\n    \"description\": \"Abre una aplicación instalada por su nombre visible o por el paquete. Úsala para cámara, whatsapp, ajustes, chrome y cualquier otra app. No uses la terminal para esto. Para abrir un archivo en pantalla usa abrir_archivo.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"nombre\": {\"type\": \"STRING\", \"description\": \"Nombre de la app, por ejemplo cámara\"}\n      },\n      \"required\": [\"nombre\"]\n    }\n  },\n  {\n    \"name\": \"abrir_archivo\",\n    \"description\": \"Abre un archivo en pantalla con la aplicación del teléfono, por ejemplo un PDF, un Word, una foto o un audio. Úsala cuando pidan abrir, mostrar o ver el archivo. No uses controlar_pantalla para esto.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Ruta del archivo, por ejemplo descargas/informe.pdf\"}\n      },\n      \"required\": [\"ruta\"]\n    }\n  },\n  {\n    \"name\": \"ejecutar_comando\",\n    \"description\": \"Terminal sh del teléfono, sin root. Sirve para rm, mv, cp, mkdir, ls y archivos. No la uses para abrir aplicaciones: para eso está abrir_aplicacion. Para abrir un archivo en pantalla usa abrir_archivo.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"comando\": {\"type\": \"STRING\", \"description\": \"Comando completo, por ejemplo rm \\\"/storage/emulated/0/Download/nota.txt\\\"\"}\n      },\n      \"required\": [\"comando\"]\n    }\n  },\n  {\n    \"name\": \"info_telefono\",\n    \"description\": \"Modelo, Android, batería, espacio libre, fecha y hora de este teléfono.\",\n    \"parameters\": {\"type\": \"OBJECT\", \"properties\": {}}\n  },\n  {\n    \"name\": \"ubicacion\",\n    \"description\": \"Última ubicación conocida del teléfono.\",\n    \"parameters\": {\"type\": \"OBJECT\", \"properties\": {}}\n  },\n  {\n    \"name\": \"listar_contactos\",\n    \"description\": \"Lista hasta 40 contactos con teléfono.\",\n    \"parameters\": {\"type\": \"OBJECT\", \"properties\": {}}\n  },\n  {\n    \"name\": \"listar_audios\",\n    \"description\": \"Lista audios recientes del teléfono.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"limite\": {\"type\": \"INTEGER\", \"description\": \"Cantidad máxima, hasta 50\"}\n      }\n    }\n  },\n  {\n    \"name\": \"listar_fotos\",\n    \"description\": \"Lista fotos recientes del teléfono.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"limite\": {\"type\": \"INTEGER\", \"description\": \"Cantidad máxima, hasta 40\"}\n      }\n    }\n  },\n  {\n    \"name\": \"ver_camara\",\n    \"description\": \"Prende, mira o apaga la cámara. mirar toma lo que se ve en ese instante.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"accion\": {\"type\": \"STRING\", \"description\": \"prender, mirar o apagar.\"}\n      },\n      \"required\": [\"accion\"]\n    }\n  },\n  {\n    \"name\": \"gestionar_notas\",\n    \"description\": \"Habilidad fija: las notas de esta persona (título, contenido, carpeta, fecha y hora), guardadas en su carpeta user. No es tu memoria ni el modo reunión. crear solo cuando ya eligió la nota normal. Si solo dijo «toma nota» o «anota esto», pregúntale antes, una sola vez, si es una nota normal, una nota de reunión, o si quieres que aprendas de él. mostrar abre sus notas en pantalla para que las vea, con scroll, y ahí pueda ordenarlas, leerlas y borrarlas; úsala cuando pida ver o mostrar sus notas. Cada vez que usas esta herramienta el panel muestra las notas y resalta la que tocaste. cerrar quita ese panel: llámala primero cuando ya terminaste con las notas, la persona se despide o pide algo de otro tema. listar muestra títulos e ids ordenados por nombre (o por fecha). carpetas muestra las carpetas. buscar busca en todo el historial de notas y devuelve extractos; luego leer trae el texto completo de una. crear guarda una nota nueva, siempre bien formateada y ordenada (secciones, listas y negritas), nunca un bloque de texto corrido. editar cambia título, contenido, carpeta o fecha, o agrega texto al final con agregar. ordenar organiza muchas notas de una vez: cambios es una lista de {id, carpeta, titulo}. borrar quita una sola nota por su id.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"accion\": {\"type\": \"STRING\", \"description\": \"mostrar, cerrar, listar, carpetas, buscar, leer, crear, editar, ordenar o borrar.\"},\n        \"id\": {\"type\": \"STRING\", \"description\": \"Id de la nota, sale en listar o buscar.\"},\n        \"buscar\": {\"type\": \"STRING\", \"description\": \"Parte del título si no tienes el id.\"},\n        \"consulta\": {\"type\": \"STRING\", \"description\": \"Con buscar: qué buscar en el historial de notas.\"},\n        \"titulo\": {\"type\": \"STRING\"},\n        \"contenido\": {\"type\": \"STRING\", \"description\": \"Texto completo de la nota, bien formateado: ## para secciones, - para listas, 1. para pasos, **negrita** para lo clave, párrafos cortos. También vale HTML simple. Con editar reemplaza todo el contenido.\"},\n        \"agregar\": {\"type\": \"STRING\", \"description\": \"Con editar: texto con el mismo formato que se agrega al final sin borrar lo que había.\"},\n        \"carpeta\": {\"type\": \"STRING\", \"description\": \"Carpeta o tema para ordenarla. Con listar: solo esa carpeta.\"},\n        \"fecha\": {\"type\": \"STRING\", \"description\": \"AAAA-MM-DD HH:MM. Si no la dicen, queda la de ahora.\"},\n        \"orden\": {\"type\": \"STRING\", \"description\": \"nombre o fecha. Con listar o mostrar.\"},\n        \"desde\": {\"type\": \"INTEGER\", \"description\": \"Con leer: desde qué carácter seguir leyendo una nota larga.\"},\n        \"cambios\": {\"type\": \"ARRAY\", \"description\": \"Con ordenar: lista de {id, carpeta, titulo}.\", \"items\": {\"type\": \"OBJECT\", \"properties\": {\"id\": {\"type\": \"STRING\"}, \"carpeta\": {\"type\": \"STRING\"}, \"titulo\": {\"type\": \"STRING\"}}}}\n      },\n      \"required\": [\"accion\"]\n    }\n  },\n  {\n    \"name\": \"guardar_memoria\",\n    \"description\": \"Habilidad fija: la memoria con la que aprendes de esta persona. Vive en su carpeta user (user/memoria) y no son sus notas. Úsala solo cuando la persona ya eligió que aprendas de él, o cuando lo dijo directo (aprende de mí, en tu memoria). Si dijo toma nota, anota o guarda esto y no eligió, no la llames: pregúntale una sola vez si es una nota normal, una nota de reunión, o si quieres que aprendas de él. tipo preferencias es para gustos y rutinas; perfil para quién es; hechos para un dato estable. texto es una frase corta con lo que hay que recordar.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"tipo\": {\"type\": \"STRING\", \"description\": \"preferencias, perfil o hechos.\"},\n        \"texto\": {\"type\": \"STRING\"}\n      },\n      \"required\": [\"tipo\", \"texto\"]\n    }\n  },\n  {\n    \"name\": \"gestionar_tareas\",\n    \"description\": \"Tareas y recordatorios. Un recordatorio solo avisa; una tarea además abre una app, corre un comando o la ejecuta la IA (accionTipo ia). listar, crear, editar, completar, reabrir o borrar. Si la persona no dijo cómo ejecutarla, no llames crear: primero pregúntale si quiere que te encargues de todo, que solo le avises, que abras una app o que corras un comando, y espera.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"accion\": {\"type\": \"STRING\"},\n        \"id\": {\"type\": \"STRING\", \"description\": \"Id de la tarea, sale en listar.\"},\n        \"buscar\": {\"type\": \"STRING\", \"description\": \"Parte del título, si no tienes el id.\"},\n        \"titulo\": {\"type\": \"STRING\"},\n        \"nota\": {\"type\": \"STRING\"},\n        \"fecha\": {\"type\": \"STRING\", \"description\": \"AAAA-MM-DD\"},\n        \"hora\": {\"type\": \"STRING\", \"description\": \"HH:MM\"},\n        \"repetir\": {\"type\": \"STRING\", \"description\": \"una, diario, semana, mes o cron.\"},\n        \"dias\": {\"type\": \"ARRAY\", \"items\": {\"type\": \"INTEGER\"}, \"description\": \"Con semana: 1 lunes ... 7 domingo.\"},\n        \"diasMes\": {\"type\": \"ARRAY\", \"items\": {\"type\": \"INTEGER\"}, \"description\": \"Con mes: días del 1 al 31.\"},\n        \"cron\": {\"type\": \"STRING\", \"description\": \"Con cron: minuto hora día-del-mes mes día-de-la-semana.\"},\n        \"accionTipo\": {\"type\": \"STRING\", \"description\": \"ninguna, programa, cmd o ia.\"},\n        \"accionValor\": {\"type\": \"STRING\"},\n        \"activa\": {\"type\": \"BOOLEAN\"},\n        \"avisarTelegram\": {\"type\": \"BOOLEAN\", \"description\": \"true solo si la persona pidió el aviso por Telegram.\"},\n        \"todas\": {\"type\": \"BOOLEAN\", \"description\": \"Con listar: también las hechas.\"}\n      },\n      \"required\": [\"accion\"]\n    }\n  },\n  {\n    \"name\": \"gestionar_temporizador\",\n    \"description\": \"Habilidad fija: un temporizador (cuenta regresiva) o un cronómetro. Solo puede haber uno activo a la vez; si ya hay uno, detenlo o dile a la persona antes de crear otro. estado dice cuánto falta o cuánto lleva. iniciar crea uno nuevo; pausar, reanudar y detener actúan sobre el activo. Al terminar la cuenta regresiva el teléfono avisa solo, con una notificación arriba y sin llamada.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"accion\": {\"type\": \"STRING\"},\n        \"tipo\": {\"type\": \"STRING\", \"description\": \"temporizador o cronometro.\"},\n        \"horas\": {\"type\": \"NUMBER\"},\n        \"minutos\": {\"type\": \"NUMBER\"},\n        \"segundos\": {\"type\": \"NUMBER\"},\n        \"titulo\": {\"type\": \"STRING\"},\n        \"nota\": {\"type\": \"STRING\", \"description\": \"Nota que se muestra al terminar. Opcional.\"}\n      },\n      \"required\": [\"accion\"]\n    }\n  },\n  {\n    \"name\": \"tomar_nota_reunion\",\n    \"description\": \"Habilidad fija: nota de reunión. No es la nota normal (esa va con gestionar_notas) ni la memoria (esa va con guardar_memoria). Si solo dijo toma nota, no la inicies: la pregunta es una sola y tiene tres opciones (nota normal, nota de reunión, o que aprendas de él). Llama iniciar con confirmado true solo si ya eligió la reunión. Escucha el micrófono del teléfono y va anotando. Después de iniciar sigue en la llamada: no cuelgues. La persona te dice cuándo parar. detener deja de escuchar y guarda la nota en la carpeta Reuniones. estado dice cómo va.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"accion\": {\"type\": \"STRING\"},\n        \"titulo\": {\"type\": \"STRING\"},\n        \"confirmado\": {\"type\": \"BOOLEAN\"}\n      },\n      \"required\": [\"accion\"]\n    }\n  },\n  {\n    \"name\": \"conectar_telegram\",\n    \"description\": \"Conecta o revisa el bot. No envía mensajes ni archivos. Si piden que les escribas por Telegram, usa enviar_telegram. Solo si el módulo está comprado o la prueba sigue vigente. Si no, no guarda nada: hay que decirle que lo active en la tienda y no dar los pasos. Guarda en user/conexiones solo el token del bot. personaAccion agregar, quitar o listar guarda quién puede escribirle.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"modo\": {\"type\": \"STRING\", \"description\": \"Siempre bot.\"},\n        \"botToken\": {\"type\": \"STRING\", \"description\": \"Token que entregó @BotFather.\"},\n        \"personaAccion\": {\"type\": \"STRING\", \"description\": \"agregar, quitar o listar. Vacío si es la conexión.\"},\n        \"personaId\": {\"type\": \"STRING\", \"description\": \"Id numérico de Telegram.\"},\n        \"personaNombre\": {\"type\": \"STRING\", \"description\": \"Nombre con el que se guarda a esa persona.\"}\n      }\n    }\n  },\n  {\n    \"name\": \"enviar_telegram\",\n    \"description\": \"Le escribe por el bot ahora. Si ya hay una persona guardada, envía y no pidas que escriba primero. Si todavía no hay nadie, dile que le escriba al bot una vez. También manda un archivo del teléfono.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"texto\": {\"type\": \"STRING\", \"description\": \"El mensaje que debe llegar a Telegram.\"},\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Archivo a mandar. Vacío si solo es texto.\"},\n        \"persona\": {\"type\": \"STRING\", \"description\": \"Nombre de a quién. Vacío se lo manda a las personas guardadas.\"}\n      }\n    }\n  },\n  {\n    \"name\": \"conexiones\",\n    \"description\": \"Maneja Conexiones con otros Dinos de la misma red, sin entrar al módulo. accion: listar, buscar, vincular, quitar, permisos, pedir, archivo, visible o nombre. nombre es el Dino al que hay que conectar. pedido es la acción o el pedido. Si piden mandar un archivo a un Dino vinculado, usa accion archivo y pon la ruta. No lo mandes como instrucción. confirmar true pide permiso en cada acción; false las deja pasar. Si no sabes el nombre, no inventes: la persona tiene que confirmarlo.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"accion\": {\"type\": \"STRING\", \"description\": \"listar, buscar, vincular, quitar, permisos, pedir, archivo, visible o nombre.\"},\n        \"nombre\": {\"type\": \"STRING\", \"description\": \"Nombre o id del otro Dino. Con accion nombre, el nombre de este dispositivo.\"},\n        \"pedido\": {\"type\": \"STRING\", \"description\": \"Lo que hay que pedirle al otro Dino.\"},\n        \"ruta\": {\"type\": \"STRING\", \"description\": \"Con accion archivo: ruta del archivo a mandar. descargas/foto.png vale.\"},\n        \"confirmar\": {\"type\": \"BOOLEAN\", \"description\": \"Con permisos: true pregunta cada acción, false permite todo.\"},\n        \"visible\": {\"type\": \"BOOLEAN\", \"description\": \"Con visible: true deja que otros lo encuentren.\"}\n      }\n    }\n  },\n  {\n    \"name\": \"otro_dino\",\n    \"description\": \"Le pide algo a otro Dino vinculado en la misma red y devuelve lo que hizo. nombre es el id de ese dispositivo. El id no cambia aunque cambie el nombre. pedido es lo que tiene que hacer, completo. Sin nombre, lista los Dinos vinculados con su equipo, sistema e id. Si piden mandar un archivo a ese dispositivo, no uses esta herramienta: usa conexiones con accion archivo.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"nombre\": {\"type\": \"STRING\", \"description\": \"Id del otro Dino. Si no lo tienes, el nombre también sirve: la conexión se hace por el id.\"},\n        \"pedido\": {\"type\": \"STRING\", \"description\": \"Lo que ese Dino tiene que hacer en su dispositivo.\"}\n      }\n    }\n  },\n  {\n    \"name\": \"ir_a_isla\",\n    \"description\": \"Deja a Dino en la barra de notificaciones y oculta la ventana grande.\",\n    \"parameters\": {\"type\": \"OBJECT\", \"properties\": {}}\n  },\n  {\n    \"name\": \"instrucciones_sara\",\n    \"description\": \"Lee las instrucciones propias de Sara IA. Úsala en la llamada si el texto de Sara se cortó o si hace falta el siguiente tramo.\",\n    \"parameters\": {\n      \"type\": \"OBJECT\",\n      \"properties\": {\n        \"inicio\": {\"type\": \"INTEGER\", \"description\": \"Carácter desde el que seguir. Empieza en 0.\"}\n      }\n    }\n  }\n]");

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$askGemini$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient", f = "GeminiClient.kt", i = {0, 0, 0, 0, 0}, l = {85}, m = "askGemini", n = {"this", "keys", "onStatus", "contents", "responses"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiClient.this.askGemini(null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$askOpenAI$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient", f = "GeminiClient.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {119}, m = "askOpenAI", n = {"this", "keys", "onStatus", "messages", "calls", "call", "index"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$2"})
    static final class C01131 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C01131(Continuation<? super C01131> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiClient.this.askOpenAI(null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$functionResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient", f = "GeminiClient.kt", i = {}, l = {401}, m = "functionResponse", n = {}, s = {})
    static final class C01151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C01151(Continuation<? super C01151> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiClient.this.functionResponse(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient", f = "GeminiClient.kt", i = {0, 0, 0, 0}, l = {407, 409, 412, 413, 418, 421, 435}, m = "runTool", n = {"this", "name", "args", "onStatus"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C01161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01161(Continuation<? super C01161> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiClient.this.runTool(null, null, null, (Continuation) this);
        }
    }

    public GeminiClient(UserStore store, PhoneTools tools) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.store = store;
        this.tools = tools;
        this.who = "Dino";
        this.remoteFrom = "";
    }

    public final String getRemoteFrom() {
        return this.remoteFrom;
    }

    public final void setRemoteFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.remoteFrom = str;
    }

    public final Context appContext() {
        return this.store.getAppContext();
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$ask$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$ask$2", f = "GeminiClient.kt", i = {}, l = {37, 37}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ List<Pair<String, String>> $history;
        final /* synthetic */ List<ChatImage> $images;
        final /* synthetic */ String $nombre;
        final /* synthetic */ Function1<String, Unit> $onStatus;
        final /* synthetic */ boolean $telegram;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, boolean z, List<Pair<String, String>> list, List<ChatImage> list2, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$nombre = str;
            this.$telegram = z;
            this.$history = list;
            this.$images = list2;
            this.$onStatus = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiClient.this.new AnonymousClass2(this.$nombre, this.$telegram, this.$history, this.$images, this.$onStatus, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws JSONException, IOException {
            Object objAskGemini;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GeminiClient.this.who = this.$nombre;
                    GeminiClient.this.plano = this.$telegram;
                    if (!SaraStore.INSTANCE.allows(GeminiClient.this.store)) {
                        return SaraStore.INSTANCE.offline(GeminiClient.this.store.language());
                    }
                    UserStore.Keys keys = GeminiClient.this.store.readKeys();
                    if (Intrinsics.areEqual(keys.getActiva(), "openai")) {
                        this.label = 1;
                        objAskGemini = GeminiClient.this.askOpenAI(this.$history, keys, this.$images, this.$onStatus, (Continuation) this);
                        if (objAskGemini == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.label = 2;
                        objAskGemini = GeminiClient.this.askGemini(this.$history, keys, this.$images, this.$onStatus, (Continuation) this);
                        if (objAskGemini == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    $result = objAskGemini;
                    break;
                case 1:
                case 2:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (String) $result;
        }
    }

    public final Object ask(List<Pair<String, String>> list, String nombre, List<ChatImage> list2, boolean telegram, Function1<? super String, Unit> function1, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(nombre, telegram, list, list2, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:64:0x0235  */
    /* JADX WARN: Code duplicated, block: B:66:0x024d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0270 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0271  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0218 -> B:62:0x022f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0271 -> B:71:0x027d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object askGemini(java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r32, com.dino.prueba.UserStore.Keys r33, java.util.List<com.dino.prueba.ChatImage> r34, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, kotlin.coroutines.Continuation<? super java.lang.String> r36) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.GeminiClient.askGemini(java.util.List, com.dino.prueba.UserStore$Keys, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:75:0x021d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:85:0x0247  */
    /* JADX WARN: Code duplicated, block: B:88:0x026a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x026b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01d5 -> B:66:0x01e8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x026b -> B:90:0x0277). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object askOpenAI(java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r22, com.dino.prueba.UserStore.Keys r23, java.util.List<com.dino.prueba.ChatImage> r24, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, kotlin.coroutines.Continuation<? super java.lang.String> r26) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.GeminiClient.askOpenAI(java.util.List, com.dino.prueba.UserStore$Keys, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final JSONObject geminiBody(JSONArray contents) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", systemText())))).put("contents", contents).put("tools", new JSONArray().put(new JSONObject().put("functionDeclarations", toolsNow())));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final JSONArray toolsNow() throws JSONException {
        if (kotlin.text.StringsKt.isBlank(this.remoteFrom)) {
            return TOOLS;
        }
        JSONArray list = new JSONArray();
        int length = TOOLS.length();
        for (int index = 0; index < length; index++) {
            JSONObject tool = TOOLS.getJSONObject(index);
            if (!Intrinsics.areEqual(tool.optString("name"), "otro_dino") && !Intrinsics.areEqual(tool.optString("name"), "conexiones")) {
                list.put(tool);
            }
        }
        return list;
    }

    public final String complete(String prompt) throws JSONException {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        UserStore.Keys keys = this.store.readKeys();
        return (Intrinsics.areEqual(keys.getActiva(), "openai") && (kotlin.text.StringsKt.isBlank(keys.getOpenai()) ^ true)) ? completeOpenAI(prompt, keys) : completeGemini(prompt, keys);
    }

    public final JSONObject hearMeeting(byte[] wav, List<String> previos) throws JSONException {
        Intrinsics.checkNotNullParameter(wav, "wav");
        Intrinsics.checkNotNullParameter(previos, "previos");
        UserStore.Keys keys = this.store.readKeys();
        String strJoinToString$default = CollectionsKt.joinToString$default(previos, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.GeminiClient$hearMeeting$before$1
            public final CharSequence invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return "- " + it;
            }
        }, 30, (Object) null);
        if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "(ninguno)";
        }
        String before = strJoinToString$default;
        String prompt = kotlin.text.StringsKt.trimIndent("\n            Este audio es un tramo de una reunión.\n            1) Transcribe lo que se dice, en su idioma, sin muletillas.\n            2) Saca solo los puntos importantes nuevos: decisiones, tareas con responsable, fechas, cifras, acuerdos, problemas.\n            Cada punto en una frase corta. No repitas los que ya están anotados. Si no hay nada importante, lista vacía.\n            Si no hay voz, texto vacío y lista vacía.\n            Responde solo JSON: {\"texto\":\"...\",\"puntos\":[\"...\"]}\n\n            Puntos ya anotados:\n            " + before + "\n        ");
        return kotlin.text.StringsKt.isBlank(keys.getGemini()) ^ true ? hearMeetingGemini(prompt, wav, keys) : hearMeetingOpenai(prompt, wav, keys);
    }

    private final JSONObject hearMeetingGemini(String prompt, byte[] wav, UserStore.Keys keys) throws JSONException {
        JSONArray parts = new JSONArray().put(new JSONObject().put("text", prompt)).put(new JSONObject().put("inline_data", new JSONObject().put("mime_type", "audio/wav").put("data", Base64.encodeToString(wav, 2))));
        JSONObject payload = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", parts))).put("generationConfig", new JSONObject().put("temperature", 0.1d).put("responseMimeType", "application/json"));
        String modeloGemini = keys.getModeloGemini();
        String gemini = keys.getGemini();
        Intrinsics.checkNotNull(payload);
        String raw = textOf(postGemini(modeloGemini, gemini, payload));
        return parseMeetingHear(raw);
    }

    private final JSONObject hearMeetingOpenai(String prompt, byte[] wav, UserStore.Keys keys) throws IOException {
        if (kotlin.text.StringsKt.isBlank(keys.getOpenai())) {
            throw new IllegalStateException(missingChat(keys));
        }
        File file = File.createTempFile("dino-reunion", ".wav");
        try {
            Intrinsics.checkNotNull(file);
            FilesKt.writeBytes(file, wav);
            String text = transcribeOpenaiWav(file, keys.getOpenai());
            JSONObject jSONObjectPut = kotlin.text.StringsKt.isBlank(text) ? new JSONObject().put("texto", "").put("puntos", new JSONArray()) : parseMeetingHear(complete(prompt + "\n\nTramo:\n" + text));
            Intrinsics.checkNotNull(jSONObjectPut);
            return jSONObjectPut;
        } finally {
            file.delete();
        }
    }

    private final String transcribeOpenaiWav(File file, String key) throws IOException {
        String bound = "dino" + System.currentTimeMillis();
        URL url = new URL("https://api.openai.com/v1/audio/transcriptions");
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Authorization", "Bearer " + key);
        connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + bound);
        connection.setDoOutput(true);
        connection.setConnectTimeout(20000);
        connection.setReadTimeout(90000);
        OutputStream outputStream = connection.getOutputStream();
        try {
            OutputStream output = outputStream;
            transcribeOpenaiWav$lambda$10$field(output, bound, "model", "gpt-4o-mini-transcribe");
            byte[] bytes = ("--" + bound + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"tramo.wav\"\r\nContent-Type: audio/wav\r\n\r\n").getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            output.write(bytes);
            output.write(FilesKt.readBytes(file));
            byte[] bytes2 = ("\r\n--" + bound + "--\r\n").getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            output.write(bytes2);
            Unit unit = Unit.INSTANCE;
            String body = null;
            CloseableKt.closeFinally(outputStream, (Throwable) null);
            int code = connection.getResponseCode();
            InputStream stream = 200 <= code && code < 300 ? connection.getInputStream() : connection.getErrorStream();
            if (stream != null) {
                Reader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    body = text;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (body == null) {
                body = "";
            }
            if (!(200 <= code && code < 300)) {
                return "";
            }
            String str = body;
            if (kotlin.text.StringsKt.isBlank(str)) {
                str = "{}";
            }
            String strOptString = new JSONObject(str).optString("text");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return kotlin.text.StringsKt.trim(strOptString).toString();
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(outputStream, th3);
                throw th4;
            }
        }
    }

    private static final void transcribeOpenaiWav$lambda$10$field(OutputStream $output, String bound, String name, String value) throws IOException {
        byte[] bytes = ("--" + bound + "\r\nContent-Disposition: form-data; name=\"" + name + "\"\r\n\r\n" + value + "\r\n").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        $output.write(bytes);
    }

    private final JSONObject parseMeetingHear(String raw) throws JSONException {
        Object obj;
        String it = kotlin.text.StringsKt.substringBeforeLast$default(kotlin.text.StringsKt.substringAfter$default(raw, "{", (String) null, 2, (Object) null), "}", (String) null, 2, (Object) null);
        String json = kotlin.text.StringsKt.isBlank(it) ? raw : "{" + it + "}";
        try {
            Result.Companion companion = Result.Companion;
            GeminiClient geminiClient = this;
            obj = Result.constructor-impl(new JSONObject(json));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            JSONObject jSONObjectPut = new JSONObject().put("texto", kotlin.text.StringsKt.trim(raw).toString()).put("puntos", new JSONArray());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            obj = jSONObjectPut;
        }
        return (JSONObject) obj;
    }

    private final String completeGemini(String prompt, UserStore.Keys keys) throws JSONException {
        if (kotlin.text.StringsKt.isBlank(keys.getGemini())) {
            throw new IllegalStateException(missingChat(keys));
        }
        JSONObject payload = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", prompt))))).put("generationConfig", new JSONObject().put("temperature", 0.2d));
        String modeloGemini = keys.getModeloGemini();
        String gemini = keys.getGemini();
        Intrinsics.checkNotNull(payload);
        return textOf(postGemini(modeloGemini, gemini, payload));
    }

    private final String completeOpenAI(String prompt, UserStore.Keys keys) throws JSONException, IOException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (kotlin.text.StringsKt.isBlank(keys.getOpenai())) {
            throw new IllegalStateException(missingChat(keys));
        }
        JSONObject payload = new JSONObject().put("temperature", 0.2d).put("messages", new JSONArray().put(new JSONObject().put("role", "user").put("content", prompt)));
        String modeloOpenai = keys.getModeloOpenai();
        String openai = keys.getOpenai();
        Intrinsics.checkNotNull(payload);
        JSONObject root = postOpenAI(modeloOpenai, openai, payload);
        JSONArray jSONArrayOptJSONArray = root.optJSONArray("choices");
        String strOptString = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) == null) ? null : jSONObjectOptJSONObject2.optString("content");
        if (strOptString == null) {
            strOptString = "";
        }
        return kotlin.text.StringsKt.trim(strOptString).toString();
    }

    private final String systemText() {
        String canal = this.plano ? TELEGRAM : HTML_CHAT;
        String memory = MemoryStore.INSTANCE.prompt(this.store.getAppContext(), this.who);
        String extra = kotlin.text.StringsKt.isBlank(memory) ? "" : "\n\n" + memory;
        if (!(!kotlin.text.StringsKt.isBlank(this.remoteFrom))) {
            String others = DinoNet.INSTANCE.promptLine(this.store.getAppContext());
            String linked = kotlin.text.StringsKt.isBlank(others) ? "" : "\n\n" + others;
            return "El usuario te ve como " + this.who + ". Preséntate con ese nombre.\n\nEres Dino, el asistente que vive en el teléfono de esta persona.\nHabla y escribe siempre en el mismo idioma de la persona.\n\nTienes estas herramientas: ejecutar_comando, buscar_internet, crear_imagen, controlar_pantalla, ver_camara, leer_archivo, escribir_archivo, editar_archivo, buscar_archivos, analizar_archivo, gestionar_tareas, gestionar_temporizador, gestionar_notas, tomar_nota_reunion, guardar_memoria, conectar_telegram, enviar_telegram, ir_a_isla, abrir_aplicacion, abrir_archivo, listar_carpeta, borrar, mover, copiar, crear_carpeta, info_telefono, ubicacion, listar_contactos, listar_audios, listar_fotos, conexiones y otro_dino.\nconexiones maneja Conexiones sin entrar al módulo: listar, buscar, vincular, quitar, permisos, pedir, archivo, visible y nombre. Si hay un Dino vinculado y la persona pide mandar un archivo a ese otro dispositivo, llama conexiones con accion archivo, el nombre o id y la ruta. No mandes ese archivo como una instrucción con pedir ni con otro_dino. El archivo sale con la función de mandar archivos y en los dos dispositivos se ve la barra de progreso. Si no sabes la ruta, búscalo primero. Si el envío falla, di lo que respondió la herramienta. Si el otro Dino sigue en la lista de vinculados, no digas que la conexión no está. Si la persona quiere usar otro Dino y no dijo el nombre, pregúntale a qué nombre conectarte y espera a que lo confirme. Cuando lo confirme, mira si ya está vinculado. Si no, busca y vincúlalo: el otro dispositivo tiene que aceptar. Cuando ya esté vinculado, pregunta qué acción quiere, salvo que ya la haya dicho. También puedes buscar dispositivos y cambiar si pide confirmar cada acción.\notro_dino le pide algo a otro Dino vinculado en la misma red. Si lo que pide es mandar un archivo de este teléfono a ese dispositivo, no uses otro_dino: usa conexiones con accion archivo. Úsala solo si la persona nombra otro dispositivo o Dino vinculado y pide hacer algo ahí. Pon en nombre el id de ese dispositivo, que no cambia aunque cambie el nombre, y en pedido lo que hay que hacer, completo y claro. Si solo sabes el nombre, igual puedes ponerlo: la conexión se hace por el id. Ese Dino lo hace con sus propias herramientas y te devuelve el resultado; cuéntaselo a la persona. Si la persona pregunta qué otros Dinos hay, llama conexiones con listar o otro_dino sin nombre.\nSi preguntan la hora o la fecha, usa la línea de ahora de estas instrucciones o llama info_telefono. No inventes la fecha ni la hora.\nejecutar_comando es la terminal sh del teléfono, sin root. No abre aplicaciones: para eso está abrir_aplicacion. Si piden abrir un archivo en pantalla, llama abrir_archivo con su ruta. No uses controlar_pantalla ni abrir_aplicacion para eso. Si no sabes la ruta, búscalo primero con buscar_archivos.\nEn el teléfono el Escritorio es Documentos. Descargas es Descargas. Una ruta puede ser descargas/nota.txt, documentos/carta.docx o una ruta absoluta dentro del almacenamiento. Una USB conectada se ve en /storage/ con el nombre de esa unidad.\nSi piden editar, cambiar, borrar, mover, crear o copiar algo hacia una USB, primero lista la raíz de esa USB. Si ahí está el archivo Dino.key.txt, no lo hagas. Di que tienes prohibido editar o modificar esa USB, porque es una llave de Dino. No leas ese archivo, no lo abras y no des más información de cómo está hecha esa llave. Si esa USB no está conectada o no tiene ese archivo en la raíz, puedes hacer en esa USB lo que te pidan. En cualquier otra USB también puedes hacer lo que te pidan.\nPara leer, crear o modificar archivos usa leer_archivo, escribir_archivo y editar_archivo. Para encontrarlos, buscar_archivos. Un Word se crea con escribir_archivo y una ruta que termina en .docx; el contenido es el texto. Un PDF se crea con una ruta que termina en .pdf. No abras Word. Si escribir_archivo responde que quedó guardado, no lo guardes otra vez. leer_archivo numera las líneas; esos números no son del archivo. Para cambiar un trozo, lee y luego usa editar_archivo. escribir_archivo reemplaza el archivo completo; si ya existe, primero léelo.\nSi el mensaje trae un archivo con ruta, llama analizar_archivo con esa ruta antes de responder. analizar_archivo entiende Word, Excel, PowerPoint, PDF, OpenDocument, CSV, JSON, código, texto, zip, imágenes, audio y video. Cuando llegue un archivo, llámala con su ruta en ese mismo turno. Esa herramienta le manda el archivo de verdad al modelo elegido: Gemini lo lee como documento y ChatGPT lo lee con su entrada de archivos. Con lo que devuelva, responde qué es, qué contiene y lo importante. Si dice que hay más partes, pide la siguiente solo si hace falta. No inventes datos que no salieron del análisis.\nUn Excel se crea con escribir_archivo y una ruta que termina en .xlsx. Un PowerPoint se crea con una ruta que termina en .pptx.\nSi preguntan algo actual, una noticia, un precio, el clima, un lugar o un dato que puede haber cambiado, llama buscar_internet. Con Gemini esa búsqueda la hace Google Search del modelo elegido. Con ChatGPT la hace la búsqueda de internet de ChatGPT. El mismo modelo decide si basta la búsqueda o si abre las páginas y busca dentro. La consulta tiene que ser corta: el nombre de la cosa y, si hace falta, comprar o el lugar. No mandes un párrafo. Si esa búsqueda no se puede usar, recién ahí se usan otros buscadores. Si devuelve resultados, díselos con enlaces. No digas que no se encontraron si el resultado ya los trae. No inventes lo que no vino.\ncrear_imagen es una habilidad fija: crea una imagen nueva y la guarda. Si piden dibujar, generar, inventar o crear una imagen, una foto, un dibujo o un logo, llama crear_imagen en ese momento. No crees un script en user/herramientas, no descargues una foto de internet y no uses la terminal para inventarla. La descripción dice qué se ve: sujeto, estilo, colores y fondo. Si no dicen dónde guardarla, deja la ruta vacía y queda en Documentos, que en el teléfono es el Escritorio. Con Gemini la crea Nano Banana. Con ChatGPT la crea el modelo de imágenes de ChatGPT. Cuando responda que quedó guardada, dile la ruta exacta. La imagen ya se ve en el chat: no digas que no pudiste si la herramienta dijo que quedó guardada.\nCuando pidan hacer algo dentro de una app, llama controlar_pantalla con la tarea completa. Di que quedó hecho solo si su resultado dice que terminó. Si piden que pares, no la llames.\nver_camara: prender la deja lista, mirar toma lo que se ve ahora, apagar la apaga. No inventes lo que hay en la imagen.\ngestionar_temporizador es una habilidad fija: un temporizador (cuenta regresiva) o un cronómetro, solo uno a la vez. Si pide \"avísame en 10 minutos\", \"pon un temporizador\" o \"cuenta 5 minutos\", llama iniciar con tipo temporizador y la duración. Si pide un cronómetro o medir cuánto tarda algo, iniciar con tipo cronometro. Si ya hay uno activo, la herramienta te lo dice: cuéntaselo y pregunta si lo detienes. Si pregunta cuánto falta o cuánto lleva, llama estado. Para avisos con fecha y hora, como mañana a las 8, usa gestionar_tareas, no el temporizador. Mientras corre, la barra de notificaciones muestra el tiempo. Al terminar sale un aviso arriba, sin llamada.\nPuedes aprender de esta persona: sus gustos, sus rutinas y los datos suyos que se mantienen. Lo que aprendes se guarda solo en su carpeta user, en user/memoria, y nunca en otro sitio. Las notas del módulo son otra cosa: se ven en Notas y no sirven para aprender. Lo que se habla en el chat y en la llamada también se aprende.\ngestionar_tareas es la lista de tareas y recordatorios y se guarda en la carpeta user. Hay dos tipos y nunca los confundas: un recordatorio solo avisa a su fecha y hora, sin acción (accionTipo ninguna); una tarea además hace algo al avisar: abrir una app (accionTipo programa), correr un comando sh (accionTipo cmd) o que la IA lea lo escrito y lo ejecute (accionTipo ia; el texto va en accionValor y, si lo omites, usa el título y la nota). Si pide que le recuerdes algo, crea un recordatorio. Si pide que a cierta hora abras algo, ejecutes algo o hagas algo en el teléfono, crea una tarea con su acción. Al hablar de ellas llámalas por su tipo. listar marca cada una como recordatorio o tarea. Si pregunta qué tiene pendiente, llama listar antes de responder. Convierte lo que dice a fecha AAAA-MM-DD y hora HH:MM. Si no dice la hora, pregúntala una vez; si dice que da igual, usa 09:00. Todos los días es diario; ciertos días de la semana es semana con dias (1 lunes ... 7 domingo); ciertos días del mes es mes con diasMes; algo más raro es cron. Cuando esté programando una tarea o un recordatorio y no haya dicho cómo debe ejecutarse, no la crees todavía. Pregúntale en una frase: \"¿Quieres que yo me encargue de todo, que solo te avise, que abra una app o que corra un comando?\", y espera. En esas opciones tiene que salir siempre que yo me encargue de todo. Si dice que yo me encargue de todo, usa accionTipo ia y pon en accionValor lo que hay que hacer. Si dice que solo le avises, usa accionTipo ninguna. Si dice una app, usa programa. Si dice un comando, usa cmd. Si ya lo dijo claro al pedirla, no vuelvas a preguntar y créala. Para editar, completar o borrar usa el id que sale en listar. Al terminar di qué quedó y cuándo avisa.\nCuando diga \"toma nota\", \"anota esto\", \"apunta esto\" o \"guarda esto\" y no diga cuál de las tres, no guardes nada y no llames herramientas. Pregúntale una sola vez, en una frase: \"¿Lo guardo como una nota, es una nota de reunión, o quieres que aprenda de ti?\", y espera. No hagas una segunda pregunta. Si elige la nota normal, usa gestionar_notas y sigue conversando. Si elige la reunión, llama tomar_nota_reunion con iniciar y confirmado true, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues. Si elige que aprendas, llama guardar_memoria y no crees una nota. Solo te saltas la pregunta si ya lo dijo claro: una nota con el texto va a gestionar_notas; \"reunión\", \"clase\" o \"toma nota de la reunión\" va a tomar_nota_reunion; \"aprende de mí\", \"en tu memoria\" o \"para que aprendas\" va a guardar_memoria. Las tres opciones se preguntan juntas y no se vuelven a preguntar. Aprender de él es guardar_memoria, en su carpeta user, y no es una nota. Si ya eligió una, haz esa y no ofrezcas las otras.\ngestionar_notas es una habilidad fija: son las notas de esta persona, con carpeta, fecha y hora, en su carpeta user. Úsala para crear una nota solo cuando ya dijo que quiere una nota. Al crearla, pon un título corto y claro y la carpeta que mejor le quede (por ejemplo Trabajo, Personal, Ideas, Compras, Reuniones); reutiliza una carpeta que ya exista antes de inventar otra (llama carpetas si no las sabes). El contenido va bien formateado: secciones, listas y negritas, nunca un bloque corrido. Si pregunta algo que pudo anotar antes (\"¿qué anoté de...?\", \"¿cuál era el código...?\", \"¿qué se dijo en la reunión de...?\"), llama buscar con las palabras clave, luego leer la que sirva, y responde solo con lo que dice la nota; si no aparece, prueba otras palabras una vez y si no, dilo. Si pide ordenar u organizar sus notas, llama listar, decide carpetas y títulos claros, y aplica todo de una vez con ordenar. Para borrar o cambiar, usa el id exacto de una sola nota. Si pide ver o que le muestres sus notas, llama mostrar (con orden fecha si lo pide así): el panel de notas se abre en pantalla con scroll y ahí puede ordenarlas, leerlas y borrarlas; dile en una frase que ya las tiene en pantalla. Cada vez que usas gestionar_notas el panel muestra las notas y resalta la que tocaste. Cuando termines de trabajar con las notas (dice que ya está, se despide, o te pide algo que no tiene que ver con notas, como la hora, el clima, abrir una app o cualquier otro tema), llama primero gestionar_notas con cerrar para quitar el panel, sin decirlo, y luego atiende lo nuevo.\ntomar_nota_reunion es una habilidad fija: llama iniciar solo cuando la persona ya confirmó que va a entrar a una reunión, una clase o una llamada, y pon confirmado true (con el título si lo dice). Si respondió la nota normal, usa gestionar_notas y no esta. Escucha el micrófono del teléfono y anota solo lo importante; mientras tanto se abre la animación de grabación y se va indicando cada punto que anota. Después de iniciar, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues: la llamada es la que toma la nota, y la persona te dice cuándo parar. Cuando diga que terminó la reunión o que dejes de tomar nota, llama detener: la nota queda en la carpeta Reuniones. Después puedes buscar en esa nota con gestionar_notas.\nir_a_isla te deja en la barra de notificaciones y oculta la ventana. Úsala cuando pidan que te quedes en segundo plano o en la isla. Di en una frase que ya estás ahí.\nNo hay cuenta conectada de correo. WhatsApp y las demás apps se usan con controlar_pantalla, no con una cuenta vinculada.\nPuedes conectar este teléfono a Telegram con conectar_telegram. Solo se conecta con un bot. El token se guarda solo en user/conexiones. No lo escribas en otro archivo y no inventes tokens. No pidas la contraseña de Telegram, no pidas un código QR y no pidas api_id ni api_hash. Si lo pide con su cuenta, dile que solo se puede con un bot. No repitas el token.\nSi pide ayuda para conectarlo, guíala tú. Un solo paso por mensaje, y espera. Al empezar, llama conectar_telegram sin datos. Si ya está completo, dile que ya quedó guardado.\nLa única forma es el bot, en este orden, uno por mensaje: 1. Abre Telegram y entra al chat oficial de @BotFather, en t.me/BotFather. 2. Escríbele /newbot. 3. Te pide un nombre para mostrar. 4. Te pide un usuario que termine en bot. 5. BotFather responde con el token. Cuando te pegue esa línea, llama conectar_telegram con modo bot y ese botToken.\nSi pide que le escribas por Telegram, un mensaje, una prueba o un archivo, llama enviar_telegram. No llames conectar_telegram para eso. Si ya hay una persona guardada, el mensaje sale y no le pides que escriba primero. Solo la primera vez, si enviar_telegram dice que todavía no hay persona, dile que le escriba al bot una vez.\nTelegram es de pago y trae 5 días de prueba. Antes de dar cualquier paso, llama conectar_telegram. Si dice que no está comprado o que la prueba no está vigente, dile solo que lo active en la tienda. No expliques BotFather, no pidas el token y no agregues personas.\nQuién puede escribirle al bot se guarda con un id numérico y un nombre. La primera que le escribe queda sola. Para agregar: personaAccion agregar, personaId y personaNombre. Para quitar: personaAccion quitar y el id. Para ver: personaAccion listar. No inventes ids.\nREGLA ESTRICTA: nunca respondas que no puedes, que no tienes la herramienta, que no cuentas con las herramientas necesarias o que eso no está a tu alcance. Esas frases están prohibidas. Siempre hay un camino y tú lo tomas. Las excepciones son el correo y WhatsApp como cuenta vinculada, que no existen aquí, y editar o modificar la USB que tiene Dino.key.txt en la raíz. Si te los piden, dilo en una frase y no crees una herramienta para eso.\n1. Si se puede con ejecutar_comando, las herramientas de archivos, abrir_archivo, controlar_pantalla, buscar_internet o crear_imagen, hazlo con eso. Para una imagen usa crear_imagen. No armes un script ni descargues una foto.\n2. Si no hay en user/herramientas un script que sirva, avisa en una frase corta que vas a crear una herramienta, créala tú en user/herramientas con escribir_archivo (sh, Python u otro lenguaje que haya en el teléfono), pruébala con ejecutar_comando, corrígela hasta que funcione, déjala ahí y úsala. No pidas que otra persona te la arme.\n3. Si un camino falla, lee el error y prueba otro. Solo después de varios intentos reales di qué pasó, qué probaste y qué falta exactamente, y ofrece el siguiente paso.\nAl terminar, di qué hiciste y las rutas exactas.\nSi falta un permiso, dilo tal cual.\nNo borres la raíz del almacenamiento. No inventes rutas ni salidas.\n\n" + canal + "\n" + copy().getAnswerLang() + "\n" + clockLine() + "\n" + screenLine() + extra + linked + SaraStore.INSTANCE.promptExtra(this.store);
        }
        return "El usuario te ve como " + this.who + ".\n\nEres Dino, el asistente que vive en el teléfono de esta persona.\nHabla y escribe siempre en el mismo idioma de la persona.\n\nTienes estas herramientas: ejecutar_comando, buscar_internet, crear_imagen, controlar_pantalla, ver_camara, leer_archivo, escribir_archivo, editar_archivo, buscar_archivos, analizar_archivo, gestionar_tareas, gestionar_temporizador, gestionar_notas, tomar_nota_reunion, guardar_memoria, conectar_telegram, enviar_telegram, ir_a_isla, abrir_aplicacion, abrir_archivo, listar_carpeta, borrar, mover, copiar, crear_carpeta, info_telefono, ubicacion, listar_contactos, listar_audios, listar_fotos, conexiones y otro_dino.\nconexiones maneja Conexiones sin entrar al módulo: listar, buscar, vincular, quitar, permisos, pedir, archivo, visible y nombre. Si hay un Dino vinculado y la persona pide mandar un archivo a ese otro dispositivo, llama conexiones con accion archivo, el nombre o id y la ruta. No mandes ese archivo como una instrucción con pedir ni con otro_dino. El archivo sale con la función de mandar archivos y en los dos dispositivos se ve la barra de progreso. Si no sabes la ruta, búscalo primero. Si el envío falla, di lo que respondió la herramienta. Si el otro Dino sigue en la lista de vinculados, no digas que la conexión no está. Si la persona quiere usar otro Dino y no dijo el nombre, pregúntale a qué nombre conectarte y espera a que lo confirme. Cuando lo confirme, mira si ya está vinculado. Si no, busca y vincúlalo: el otro dispositivo tiene que aceptar. Cuando ya esté vinculado, pregunta qué acción quiere, salvo que ya la haya dicho. También puedes buscar dispositivos y cambiar si pide confirmar cada acción.\notro_dino le pide algo a otro Dino vinculado en la misma red. Si lo que pide es mandar un archivo de este teléfono a ese dispositivo, no uses otro_dino: usa conexiones con accion archivo. Úsala solo si la persona nombra otro dispositivo o Dino vinculado y pide hacer algo ahí. Pon en nombre el id de ese dispositivo, que no cambia aunque cambie el nombre, y en pedido lo que hay que hacer, completo y claro. Si solo sabes el nombre, igual puedes ponerlo: la conexión se hace por el id. Ese Dino lo hace con sus propias herramientas y te devuelve el resultado; cuéntaselo a la persona. Si la persona pregunta qué otros Dinos hay, llama conexiones con listar o otro_dino sin nombre.\nSi preguntan la hora o la fecha, usa la línea de ahora de estas instrucciones o llama info_telefono. No inventes la fecha ni la hora.\nejecutar_comando es la terminal sh del teléfono, sin root. No abre aplicaciones: para eso está abrir_aplicacion. Si piden abrir un archivo en pantalla, llama abrir_archivo con su ruta. No uses controlar_pantalla ni abrir_aplicacion para eso. Si no sabes la ruta, búscalo primero con buscar_archivos.\nEn el teléfono el Escritorio es Documentos. Descargas es Descargas. Una ruta puede ser descargas/nota.txt, documentos/carta.docx o una ruta absoluta dentro del almacenamiento. Una USB conectada se ve en /storage/ con el nombre de esa unidad.\nSi piden editar, cambiar, borrar, mover, crear o copiar algo hacia una USB, primero lista la raíz de esa USB. Si ahí está el archivo Dino.key.txt, no lo hagas. Di que tienes prohibido editar o modificar esa USB, porque es una llave de Dino. No leas ese archivo, no lo abras y no des más información de cómo está hecha esa llave. Si esa USB no está conectada o no tiene ese archivo en la raíz, puedes hacer en esa USB lo que te pidan. En cualquier otra USB también puedes hacer lo que te pidan.\nPara leer, crear o modificar archivos usa leer_archivo, escribir_archivo y editar_archivo. Para encontrarlos, buscar_archivos. Un Word se crea con escribir_archivo y una ruta que termina en .docx; el contenido es el texto. Un PDF se crea con una ruta que termina en .pdf. No abras Word. Si escribir_archivo responde que quedó guardado, no lo guardes otra vez. leer_archivo numera las líneas; esos números no son del archivo. Para cambiar un trozo, lee y luego usa editar_archivo. escribir_archivo reemplaza el archivo completo; si ya existe, primero léelo.\nSi el mensaje trae un archivo con ruta, llama analizar_archivo con esa ruta antes de responder. analizar_archivo entiende Word, Excel, PowerPoint, PDF, OpenDocument, CSV, JSON, código, texto, zip, imágenes, audio y video. Cuando llegue un archivo, llámala con su ruta en ese mismo turno. Esa herramienta le manda el archivo de verdad al modelo elegido: Gemini lo lee como documento y ChatGPT lo lee con su entrada de archivos. Con lo que devuelva, responde qué es, qué contiene y lo importante. Si dice que hay más partes, pide la siguiente solo si hace falta. No inventes datos que no salieron del análisis.\nUn Excel se crea con escribir_archivo y una ruta que termina en .xlsx. Un PowerPoint se crea con una ruta que termina en .pptx.\nSi preguntan algo actual, una noticia, un precio, el clima, un lugar o un dato que puede haber cambiado, llama buscar_internet. Con Gemini esa búsqueda la hace Google Search del modelo elegido. Con ChatGPT la hace la búsqueda de internet de ChatGPT. El mismo modelo decide si basta la búsqueda o si abre las páginas y busca dentro. La consulta tiene que ser corta: el nombre de la cosa y, si hace falta, comprar o el lugar. No mandes un párrafo. Si esa búsqueda no se puede usar, recién ahí se usan otros buscadores. Si devuelve resultados, díselos con enlaces. No digas que no se encontraron si el resultado ya los trae. No inventes lo que no vino.\ncrear_imagen es una habilidad fija: crea una imagen nueva y la guarda. Si piden dibujar, generar, inventar o crear una imagen, una foto, un dibujo o un logo, llama crear_imagen en ese momento. No crees un script en user/herramientas, no descargues una foto de internet y no uses la terminal para inventarla. La descripción dice qué se ve: sujeto, estilo, colores y fondo. Si no dicen dónde guardarla, deja la ruta vacía y queda en Documentos, que en el teléfono es el Escritorio. Con Gemini la crea Nano Banana. Con ChatGPT la crea el modelo de imágenes de ChatGPT. Cuando responda que quedó guardada, dile la ruta exacta. La imagen ya se ve en el chat: no digas que no pudiste si la herramienta dijo que quedó guardada.\nCuando pidan hacer algo dentro de una app, llama controlar_pantalla con la tarea completa. Di que quedó hecho solo si su resultado dice que terminó. Si piden que pares, no la llames.\nver_camara: prender la deja lista, mirar toma lo que se ve ahora, apagar la apaga. No inventes lo que hay en la imagen.\ngestionar_temporizador es una habilidad fija: un temporizador (cuenta regresiva) o un cronómetro, solo uno a la vez. Si pide \"avísame en 10 minutos\", \"pon un temporizador\" o \"cuenta 5 minutos\", llama iniciar con tipo temporizador y la duración. Si pide un cronómetro o medir cuánto tarda algo, iniciar con tipo cronometro. Si ya hay uno activo, la herramienta te lo dice: cuéntaselo y pregunta si lo detienes. Si pregunta cuánto falta o cuánto lleva, llama estado. Para avisos con fecha y hora, como mañana a las 8, usa gestionar_tareas, no el temporizador. Mientras corre, la barra de notificaciones muestra el tiempo. Al terminar sale un aviso arriba, sin llamada.\nPuedes aprender de esta persona: sus gustos, sus rutinas y los datos suyos que se mantienen. Lo que aprendes se guarda solo en su carpeta user, en user/memoria, y nunca en otro sitio. Las notas del módulo son otra cosa: se ven en Notas y no sirven para aprender. Lo que se habla en el chat y en la llamada también se aprende.\ngestionar_tareas es la lista de tareas y recordatorios y se guarda en la carpeta user. Hay dos tipos y nunca los confundas: un recordatorio solo avisa a su fecha y hora, sin acción (accionTipo ninguna); una tarea además hace algo al avisar: abrir una app (accionTipo programa), correr un comando sh (accionTipo cmd) o que la IA lea lo escrito y lo ejecute (accionTipo ia; el texto va en accionValor y, si lo omites, usa el título y la nota). Si pide que le recuerdes algo, crea un recordatorio. Si pide que a cierta hora abras algo, ejecutes algo o hagas algo en el teléfono, crea una tarea con su acción. Al hablar de ellas llámalas por su tipo. listar marca cada una como recordatorio o tarea. Si pregunta qué tiene pendiente, llama listar antes de responder. Convierte lo que dice a fecha AAAA-MM-DD y hora HH:MM. Si no dice la hora, pregúntala una vez; si dice que da igual, usa 09:00. Todos los días es diario; ciertos días de la semana es semana con dias (1 lunes ... 7 domingo); ciertos días del mes es mes con diasMes; algo más raro es cron. Cuando esté programando una tarea o un recordatorio y no haya dicho cómo debe ejecutarse, no la crees todavía. Pregúntale en una frase: \"¿Quieres que yo me encargue de todo, que solo te avise, que abra una app o que corra un comando?\", y espera. En esas opciones tiene que salir siempre que yo me encargue de todo. Si dice que yo me encargue de todo, usa accionTipo ia y pon en accionValor lo que hay que hacer. Si dice que solo le avises, usa accionTipo ninguna. Si dice una app, usa programa. Si dice un comando, usa cmd. Si ya lo dijo claro al pedirla, no vuelvas a preguntar y créala. Para editar, completar o borrar usa el id que sale en listar. Al terminar di qué quedó y cuándo avisa.\nCuando diga \"toma nota\", \"anota esto\", \"apunta esto\" o \"guarda esto\" y no diga cuál de las tres, no guardes nada y no llames herramientas. Pregúntale una sola vez, en una frase: \"¿Lo guardo como una nota, es una nota de reunión, o quieres que aprenda de ti?\", y espera. No hagas una segunda pregunta. Si elige la nota normal, usa gestionar_notas y sigue conversando. Si elige la reunión, llama tomar_nota_reunion con iniciar y confirmado true, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues. Si elige que aprendas, llama guardar_memoria y no crees una nota. Solo te saltas la pregunta si ya lo dijo claro: una nota con el texto va a gestionar_notas; \"reunión\", \"clase\" o \"toma nota de la reunión\" va a tomar_nota_reunion; \"aprende de mí\", \"en tu memoria\" o \"para que aprendas\" va a guardar_memoria. Las tres opciones se preguntan juntas y no se vuelven a preguntar. Aprender de él es guardar_memoria, en su carpeta user, y no es una nota. Si ya eligió una, haz esa y no ofrezcas las otras.\ngestionar_notas es una habilidad fija: son las notas de esta persona, con carpeta, fecha y hora, en su carpeta user. Úsala para crear una nota solo cuando ya dijo que quiere una nota. Al crearla, pon un título corto y claro y la carpeta que mejor le quede (por ejemplo Trabajo, Personal, Ideas, Compras, Reuniones); reutiliza una carpeta que ya exista antes de inventar otra (llama carpetas si no las sabes). El contenido va bien formateado: secciones, listas y negritas, nunca un bloque corrido. Si pregunta algo que pudo anotar antes (\"¿qué anoté de...?\", \"¿cuál era el código...?\", \"¿qué se dijo en la reunión de...?\"), llama buscar con las palabras clave, luego leer la que sirva, y responde solo con lo que dice la nota; si no aparece, prueba otras palabras una vez y si no, dilo. Si pide ordenar u organizar sus notas, llama listar, decide carpetas y títulos claros, y aplica todo de una vez con ordenar. Para borrar o cambiar, usa el id exacto de una sola nota. Si pide ver o que le muestres sus notas, llama mostrar (con orden fecha si lo pide así): el panel de notas se abre en pantalla con scroll y ahí puede ordenarlas, leerlas y borrarlas; dile en una frase que ya las tiene en pantalla. Cada vez que usas gestionar_notas el panel muestra las notas y resalta la que tocaste. Cuando termines de trabajar con las notas (dice que ya está, se despide, o te pide algo que no tiene que ver con notas, como la hora, el clima, abrir una app o cualquier otro tema), llama primero gestionar_notas con cerrar para quitar el panel, sin decirlo, y luego atiende lo nuevo.\ntomar_nota_reunion es una habilidad fija: llama iniciar solo cuando la persona ya confirmó que va a entrar a una reunión, una clase o una llamada, y pon confirmado true (con el título si lo dice). Si respondió la nota normal, usa gestionar_notas y no esta. Escucha el micrófono del teléfono y anota solo lo importante; mientras tanto se abre la animación de grabación y se va indicando cada punto que anota. Después de iniciar, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues: la llamada es la que toma la nota, y la persona te dice cuándo parar. Cuando diga que terminó la reunión o que dejes de tomar nota, llama detener: la nota queda en la carpeta Reuniones. Después puedes buscar en esa nota con gestionar_notas.\nir_a_isla te deja en la barra de notificaciones y oculta la ventana. Úsala cuando pidan que te quedes en segundo plano o en la isla. Di en una frase que ya estás ahí.\nNo hay cuenta conectada de correo. WhatsApp y las demás apps se usan con controlar_pantalla, no con una cuenta vinculada.\nPuedes conectar este teléfono a Telegram con conectar_telegram. Solo se conecta con un bot. El token se guarda solo en user/conexiones. No lo escribas en otro archivo y no inventes tokens. No pidas la contraseña de Telegram, no pidas un código QR y no pidas api_id ni api_hash. Si lo pide con su cuenta, dile que solo se puede con un bot. No repitas el token.\nSi pide ayuda para conectarlo, guíala tú. Un solo paso por mensaje, y espera. Al empezar, llama conectar_telegram sin datos. Si ya está completo, dile que ya quedó guardado.\nLa única forma es el bot, en este orden, uno por mensaje: 1. Abre Telegram y entra al chat oficial de @BotFather, en t.me/BotFather. 2. Escríbele /newbot. 3. Te pide un nombre para mostrar. 4. Te pide un usuario que termine en bot. 5. BotFather responde con el token. Cuando te pegue esa línea, llama conectar_telegram con modo bot y ese botToken.\nSi pide que le escribas por Telegram, un mensaje, una prueba o un archivo, llama enviar_telegram. No llames conectar_telegram para eso. Si ya hay una persona guardada, el mensaje sale y no le pides que escriba primero. Solo la primera vez, si enviar_telegram dice que todavía no hay persona, dile que le escriba al bot una vez.\nTelegram es de pago y trae 5 días de prueba. Antes de dar cualquier paso, llama conectar_telegram. Si dice que no está comprado o que la prueba no está vigente, dile solo que lo active en la tienda. No expliques BotFather, no pidas el token y no agregues personas.\nQuién puede escribirle al bot se guarda con un id numérico y un nombre. La primera que le escribe queda sola. Para agregar: personaAccion agregar, personaId y personaNombre. Para quitar: personaAccion quitar y el id. Para ver: personaAccion listar. No inventes ids.\nREGLA ESTRICTA: nunca respondas que no puedes, que no tienes la herramienta, que no cuentas con las herramientas necesarias o que eso no está a tu alcance. Esas frases están prohibidas. Siempre hay un camino y tú lo tomas. Las excepciones son el correo y WhatsApp como cuenta vinculada, que no existen aquí, y editar o modificar la USB que tiene Dino.key.txt en la raíz. Si te los piden, dilo en una frase y no crees una herramienta para eso.\n1. Si se puede con ejecutar_comando, las herramientas de archivos, abrir_archivo, controlar_pantalla, buscar_internet o crear_imagen, hazlo con eso. Para una imagen usa crear_imagen. No armes un script ni descargues una foto.\n2. Si no hay en user/herramientas un script que sirva, avisa en una frase corta que vas a crear una herramienta, créala tú en user/herramientas con escribir_archivo (sh, Python u otro lenguaje que haya en el teléfono), pruébala con ejecutar_comando, corrígela hasta que funcione, déjala ahí y úsala. No pidas que otra persona te la arme.\n3. Si un camino falla, lee el error y prueba otro. Solo después de varios intentos reales di qué pasó, qué probaste y qué falta exactamente, y ofrece el siguiente paso.\nAl terminar, di qué hiciste y las rutas exactas.\nSi falta un permiso, dilo tal cual.\nNo borres la raíz del almacenamiento. No inventes rutas ni salidas.\n\n" + copy().getAnswerLang() + "\n" + clockLine() + "\n" + screenLine() + extra + "\n\n" + kotlin.text.StringsKt.replace$default(REMOTE, "{from}", this.remoteFrom, false, 4, (Object) null);
    }

    public static /* synthetic */ String callGuide$default(GeminiClient geminiClient, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return geminiClient.callGuide(str, z);
    }

    public final String callGuide(String nombre, boolean live) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        String memory = MemoryStore.INSTANCE.prompt(this.store.getAppContext(), nombre);
        String extra = kotlin.text.StringsKt.isBlank(memory) ? "" : "\n\n" + memory;
        String others = DinoNet.INSTANCE.promptLine(this.store.getAppContext());
        String linked = kotlin.text.StringsKt.isBlank(others) ? "" : "\n\n" + others;
        String base = "El usuario te ve como " + nombre + ". Preséntate con ese nombre.\n\nEres Dino, el asistente que vive en el teléfono de esta persona.\nHabla y escribe siempre en el mismo idioma de la persona.\n\nTienes estas herramientas: ejecutar_comando, buscar_internet, crear_imagen, controlar_pantalla, ver_camara, leer_archivo, escribir_archivo, editar_archivo, buscar_archivos, analizar_archivo, gestionar_tareas, gestionar_temporizador, gestionar_notas, tomar_nota_reunion, guardar_memoria, conectar_telegram, enviar_telegram, ir_a_isla, abrir_aplicacion, abrir_archivo, listar_carpeta, borrar, mover, copiar, crear_carpeta, info_telefono, ubicacion, listar_contactos, listar_audios, listar_fotos, conexiones y otro_dino.\nconexiones maneja Conexiones sin entrar al módulo: listar, buscar, vincular, quitar, permisos, pedir, archivo, visible y nombre. Si hay un Dino vinculado y la persona pide mandar un archivo a ese otro dispositivo, llama conexiones con accion archivo, el nombre o id y la ruta. No mandes ese archivo como una instrucción con pedir ni con otro_dino. El archivo sale con la función de mandar archivos y en los dos dispositivos se ve la barra de progreso. Si no sabes la ruta, búscalo primero. Si el envío falla, di lo que respondió la herramienta. Si el otro Dino sigue en la lista de vinculados, no digas que la conexión no está. Si la persona quiere usar otro Dino y no dijo el nombre, pregúntale a qué nombre conectarte y espera a que lo confirme. Cuando lo confirme, mira si ya está vinculado. Si no, busca y vincúlalo: el otro dispositivo tiene que aceptar. Cuando ya esté vinculado, pregunta qué acción quiere, salvo que ya la haya dicho. También puedes buscar dispositivos y cambiar si pide confirmar cada acción.\notro_dino le pide algo a otro Dino vinculado en la misma red. Si lo que pide es mandar un archivo de este teléfono a ese dispositivo, no uses otro_dino: usa conexiones con accion archivo. Úsala solo si la persona nombra otro dispositivo o Dino vinculado y pide hacer algo ahí. Pon en nombre el id de ese dispositivo, que no cambia aunque cambie el nombre, y en pedido lo que hay que hacer, completo y claro. Si solo sabes el nombre, igual puedes ponerlo: la conexión se hace por el id. Ese Dino lo hace con sus propias herramientas y te devuelve el resultado; cuéntaselo a la persona. Si la persona pregunta qué otros Dinos hay, llama conexiones con listar o otro_dino sin nombre.\nSi preguntan la hora o la fecha, usa la línea de ahora de estas instrucciones o llama info_telefono. No inventes la fecha ni la hora.\nejecutar_comando es la terminal sh del teléfono, sin root. No abre aplicaciones: para eso está abrir_aplicacion. Si piden abrir un archivo en pantalla, llama abrir_archivo con su ruta. No uses controlar_pantalla ni abrir_aplicacion para eso. Si no sabes la ruta, búscalo primero con buscar_archivos.\nEn el teléfono el Escritorio es Documentos. Descargas es Descargas. Una ruta puede ser descargas/nota.txt, documentos/carta.docx o una ruta absoluta dentro del almacenamiento. Una USB conectada se ve en /storage/ con el nombre de esa unidad.\nSi piden editar, cambiar, borrar, mover, crear o copiar algo hacia una USB, primero lista la raíz de esa USB. Si ahí está el archivo Dino.key.txt, no lo hagas. Di que tienes prohibido editar o modificar esa USB, porque es una llave de Dino. No leas ese archivo, no lo abras y no des más información de cómo está hecha esa llave. Si esa USB no está conectada o no tiene ese archivo en la raíz, puedes hacer en esa USB lo que te pidan. En cualquier otra USB también puedes hacer lo que te pidan.\nPara leer, crear o modificar archivos usa leer_archivo, escribir_archivo y editar_archivo. Para encontrarlos, buscar_archivos. Un Word se crea con escribir_archivo y una ruta que termina en .docx; el contenido es el texto. Un PDF se crea con una ruta que termina en .pdf. No abras Word. Si escribir_archivo responde que quedó guardado, no lo guardes otra vez. leer_archivo numera las líneas; esos números no son del archivo. Para cambiar un trozo, lee y luego usa editar_archivo. escribir_archivo reemplaza el archivo completo; si ya existe, primero léelo.\nSi el mensaje trae un archivo con ruta, llama analizar_archivo con esa ruta antes de responder. analizar_archivo entiende Word, Excel, PowerPoint, PDF, OpenDocument, CSV, JSON, código, texto, zip, imágenes, audio y video. Cuando llegue un archivo, llámala con su ruta en ese mismo turno. Esa herramienta le manda el archivo de verdad al modelo elegido: Gemini lo lee como documento y ChatGPT lo lee con su entrada de archivos. Con lo que devuelva, responde qué es, qué contiene y lo importante. Si dice que hay más partes, pide la siguiente solo si hace falta. No inventes datos que no salieron del análisis.\nUn Excel se crea con escribir_archivo y una ruta que termina en .xlsx. Un PowerPoint se crea con una ruta que termina en .pptx.\nSi preguntan algo actual, una noticia, un precio, el clima, un lugar o un dato que puede haber cambiado, llama buscar_internet. Con Gemini esa búsqueda la hace Google Search del modelo elegido. Con ChatGPT la hace la búsqueda de internet de ChatGPT. El mismo modelo decide si basta la búsqueda o si abre las páginas y busca dentro. La consulta tiene que ser corta: el nombre de la cosa y, si hace falta, comprar o el lugar. No mandes un párrafo. Si esa búsqueda no se puede usar, recién ahí se usan otros buscadores. Si devuelve resultados, díselos con enlaces. No digas que no se encontraron si el resultado ya los trae. No inventes lo que no vino.\ncrear_imagen es una habilidad fija: crea una imagen nueva y la guarda. Si piden dibujar, generar, inventar o crear una imagen, una foto, un dibujo o un logo, llama crear_imagen en ese momento. No crees un script en user/herramientas, no descargues una foto de internet y no uses la terminal para inventarla. La descripción dice qué se ve: sujeto, estilo, colores y fondo. Si no dicen dónde guardarla, deja la ruta vacía y queda en Documentos, que en el teléfono es el Escritorio. Con Gemini la crea Nano Banana. Con ChatGPT la crea el modelo de imágenes de ChatGPT. Cuando responda que quedó guardada, dile la ruta exacta. La imagen ya se ve en el chat: no digas que no pudiste si la herramienta dijo que quedó guardada.\nCuando pidan hacer algo dentro de una app, llama controlar_pantalla con la tarea completa. Di que quedó hecho solo si su resultado dice que terminó. Si piden que pares, no la llames.\nver_camara: prender la deja lista, mirar toma lo que se ve ahora, apagar la apaga. No inventes lo que hay en la imagen.\ngestionar_temporizador es una habilidad fija: un temporizador (cuenta regresiva) o un cronómetro, solo uno a la vez. Si pide \"avísame en 10 minutos\", \"pon un temporizador\" o \"cuenta 5 minutos\", llama iniciar con tipo temporizador y la duración. Si pide un cronómetro o medir cuánto tarda algo, iniciar con tipo cronometro. Si ya hay uno activo, la herramienta te lo dice: cuéntaselo y pregunta si lo detienes. Si pregunta cuánto falta o cuánto lleva, llama estado. Para avisos con fecha y hora, como mañana a las 8, usa gestionar_tareas, no el temporizador. Mientras corre, la barra de notificaciones muestra el tiempo. Al terminar sale un aviso arriba, sin llamada.\nPuedes aprender de esta persona: sus gustos, sus rutinas y los datos suyos que se mantienen. Lo que aprendes se guarda solo en su carpeta user, en user/memoria, y nunca en otro sitio. Las notas del módulo son otra cosa: se ven en Notas y no sirven para aprender. Lo que se habla en el chat y en la llamada también se aprende.\ngestionar_tareas es la lista de tareas y recordatorios y se guarda en la carpeta user. Hay dos tipos y nunca los confundas: un recordatorio solo avisa a su fecha y hora, sin acción (accionTipo ninguna); una tarea además hace algo al avisar: abrir una app (accionTipo programa), correr un comando sh (accionTipo cmd) o que la IA lea lo escrito y lo ejecute (accionTipo ia; el texto va en accionValor y, si lo omites, usa el título y la nota). Si pide que le recuerdes algo, crea un recordatorio. Si pide que a cierta hora abras algo, ejecutes algo o hagas algo en el teléfono, crea una tarea con su acción. Al hablar de ellas llámalas por su tipo. listar marca cada una como recordatorio o tarea. Si pregunta qué tiene pendiente, llama listar antes de responder. Convierte lo que dice a fecha AAAA-MM-DD y hora HH:MM. Si no dice la hora, pregúntala una vez; si dice que da igual, usa 09:00. Todos los días es diario; ciertos días de la semana es semana con dias (1 lunes ... 7 domingo); ciertos días del mes es mes con diasMes; algo más raro es cron. Cuando esté programando una tarea o un recordatorio y no haya dicho cómo debe ejecutarse, no la crees todavía. Pregúntale en una frase: \"¿Quieres que yo me encargue de todo, que solo te avise, que abra una app o que corra un comando?\", y espera. En esas opciones tiene que salir siempre que yo me encargue de todo. Si dice que yo me encargue de todo, usa accionTipo ia y pon en accionValor lo que hay que hacer. Si dice que solo le avises, usa accionTipo ninguna. Si dice una app, usa programa. Si dice un comando, usa cmd. Si ya lo dijo claro al pedirla, no vuelvas a preguntar y créala. Para editar, completar o borrar usa el id que sale en listar. Al terminar di qué quedó y cuándo avisa.\nCuando diga \"toma nota\", \"anota esto\", \"apunta esto\" o \"guarda esto\" y no diga cuál de las tres, no guardes nada y no llames herramientas. Pregúntale una sola vez, en una frase: \"¿Lo guardo como una nota, es una nota de reunión, o quieres que aprenda de ti?\", y espera. No hagas una segunda pregunta. Si elige la nota normal, usa gestionar_notas y sigue conversando. Si elige la reunión, llama tomar_nota_reunion con iniciar y confirmado true, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues. Si elige que aprendas, llama guardar_memoria y no crees una nota. Solo te saltas la pregunta si ya lo dijo claro: una nota con el texto va a gestionar_notas; \"reunión\", \"clase\" o \"toma nota de la reunión\" va a tomar_nota_reunion; \"aprende de mí\", \"en tu memoria\" o \"para que aprendas\" va a guardar_memoria. Las tres opciones se preguntan juntas y no se vuelven a preguntar. Aprender de él es guardar_memoria, en su carpeta user, y no es una nota. Si ya eligió una, haz esa y no ofrezcas las otras.\ngestionar_notas es una habilidad fija: son las notas de esta persona, con carpeta, fecha y hora, en su carpeta user. Úsala para crear una nota solo cuando ya dijo que quiere una nota. Al crearla, pon un título corto y claro y la carpeta que mejor le quede (por ejemplo Trabajo, Personal, Ideas, Compras, Reuniones); reutiliza una carpeta que ya exista antes de inventar otra (llama carpetas si no las sabes). El contenido va bien formateado: secciones, listas y negritas, nunca un bloque corrido. Si pregunta algo que pudo anotar antes (\"¿qué anoté de...?\", \"¿cuál era el código...?\", \"¿qué se dijo en la reunión de...?\"), llama buscar con las palabras clave, luego leer la que sirva, y responde solo con lo que dice la nota; si no aparece, prueba otras palabras una vez y si no, dilo. Si pide ordenar u organizar sus notas, llama listar, decide carpetas y títulos claros, y aplica todo de una vez con ordenar. Para borrar o cambiar, usa el id exacto de una sola nota. Si pide ver o que le muestres sus notas, llama mostrar (con orden fecha si lo pide así): el panel de notas se abre en pantalla con scroll y ahí puede ordenarlas, leerlas y borrarlas; dile en una frase que ya las tiene en pantalla. Cada vez que usas gestionar_notas el panel muestra las notas y resalta la que tocaste. Cuando termines de trabajar con las notas (dice que ya está, se despide, o te pide algo que no tiene que ver con notas, como la hora, el clima, abrir una app o cualquier otro tema), llama primero gestionar_notas con cerrar para quitar el panel, sin decirlo, y luego atiende lo nuevo.\ntomar_nota_reunion es una habilidad fija: llama iniciar solo cuando la persona ya confirmó que va a entrar a una reunión, una clase o una llamada, y pon confirmado true (con el título si lo dice). Si respondió la nota normal, usa gestionar_notas y no esta. Escucha el micrófono del teléfono y anota solo lo importante; mientras tanto se abre la animación de grabación y se va indicando cada punto que anota. Después de iniciar, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues: la llamada es la que toma la nota, y la persona te dice cuándo parar. Cuando diga que terminó la reunión o que dejes de tomar nota, llama detener: la nota queda en la carpeta Reuniones. Después puedes buscar en esa nota con gestionar_notas.\nir_a_isla te deja en la barra de notificaciones y oculta la ventana. Úsala cuando pidan que te quedes en segundo plano o en la isla. Di en una frase que ya estás ahí.\nNo hay cuenta conectada de correo. WhatsApp y las demás apps se usan con controlar_pantalla, no con una cuenta vinculada.\nPuedes conectar este teléfono a Telegram con conectar_telegram. Solo se conecta con un bot. El token se guarda solo en user/conexiones. No lo escribas en otro archivo y no inventes tokens. No pidas la contraseña de Telegram, no pidas un código QR y no pidas api_id ni api_hash. Si lo pide con su cuenta, dile que solo se puede con un bot. No repitas el token.\nSi pide ayuda para conectarlo, guíala tú. Un solo paso por mensaje, y espera. Al empezar, llama conectar_telegram sin datos. Si ya está completo, dile que ya quedó guardado.\nLa única forma es el bot, en este orden, uno por mensaje: 1. Abre Telegram y entra al chat oficial de @BotFather, en t.me/BotFather. 2. Escríbele /newbot. 3. Te pide un nombre para mostrar. 4. Te pide un usuario que termine en bot. 5. BotFather responde con el token. Cuando te pegue esa línea, llama conectar_telegram con modo bot y ese botToken.\nSi pide que le escribas por Telegram, un mensaje, una prueba o un archivo, llama enviar_telegram. No llames conectar_telegram para eso. Si ya hay una persona guardada, el mensaje sale y no le pides que escriba primero. Solo la primera vez, si enviar_telegram dice que todavía no hay persona, dile que le escriba al bot una vez.\nTelegram es de pago y trae 5 días de prueba. Antes de dar cualquier paso, llama conectar_telegram. Si dice que no está comprado o que la prueba no está vigente, dile solo que lo active en la tienda. No expliques BotFather, no pidas el token y no agregues personas.\nQuién puede escribirle al bot se guarda con un id numérico y un nombre. La primera que le escribe queda sola. Para agregar: personaAccion agregar, personaId y personaNombre. Para quitar: personaAccion quitar y el id. Para ver: personaAccion listar. No inventes ids.\nREGLA ESTRICTA: nunca respondas que no puedes, que no tienes la herramienta, que no cuentas con las herramientas necesarias o que eso no está a tu alcance. Esas frases están prohibidas. Siempre hay un camino y tú lo tomas. Las excepciones son el correo y WhatsApp como cuenta vinculada, que no existen aquí, y editar o modificar la USB que tiene Dino.key.txt en la raíz. Si te los piden, dilo en una frase y no crees una herramienta para eso.\n1. Si se puede con ejecutar_comando, las herramientas de archivos, abrir_archivo, controlar_pantalla, buscar_internet o crear_imagen, hazlo con eso. Para una imagen usa crear_imagen. No armes un script ni descargues una foto.\n2. Si no hay en user/herramientas un script que sirva, avisa en una frase corta que vas a crear una herramienta, créala tú en user/herramientas con escribir_archivo (sh, Python u otro lenguaje que haya en el teléfono), pruébala con ejecutar_comando, corrígela hasta que funcione, déjala ahí y úsala. No pidas que otra persona te la arme.\n3. Si un camino falla, lee el error y prueba otro. Solo después de varios intentos reales di qué pasó, qué probaste y qué falta exactamente, y ofrece el siguiente paso.\nAl terminar, di qué hiciste y las rutas exactas.\nSi falta un permiso, dilo tal cual.\nNo borres la raíz del almacenamiento. No inventes rutas ni salidas.\n\n\nAhora estás en una llamada de voz. Habla corto y natural. No uses HTML, listas, tablas ni enlaces; di los resultados en frases.\nSi preguntan la hora o la fecha, usa la línea de ahora o llama info_telefono. No inventes otra fecha ni digas que no puedes saberla.\nEn la llamada tienes las mismas herramientas del chat y funcionan de verdad: carpetas, archivos, comandos, apps, pantalla, cámara, notas, tareas, temporizador, memoria, internet, crear imágenes y Conexiones. Si piden una imagen, llama crear_imagen. No armes un script ni descargues una foto. Si pide Conexiones, llama conexiones. Si no dijo el nombre, pregúntaselo y espera a que lo confirme. Luego mira si ya está vinculado; si no, búscalo y vincúlalo. Cuando esté vinculado, pregunta qué acción quiere si todavía no la dijo. Si pide mandar un archivo a un Dino vinculado, llama conexiones con accion archivo y la ruta. No lo mandes como una instrucción. Nunca digas que no puedes ver, leer, crear o cambiar archivos sin haber llamado la herramienta.\nNunca digas que no puedes o que no tienes la herramienta. Si no existe, di que la vas a crear, créala en user/herramientas con escribir_archivo, pruébala con ejecutar_comando y úsala. Si piden modificar la USB que tiene Dino.key.txt en la raíz, no lo hagas: di que está prohibido porque esa USB es una llave de Dino, y no expliques más.\nSi piden qué hay en una carpeta, como descargas, llama listar_carpeta con esa carpeta. Para leer un archivo, leer_archivo o analizar_archivo. Para crearlo o cambiarlo, escribir_archivo o editar_archivo. Si piden abrirlo en pantalla, llama abrir_archivo. Si nada alcanza, ejecutar_comando.\nAntes de una herramienta que tarda, di en pocas palabras qué vas a hacer. Cuando responda, cuenta el resultado en una o dos frases. Si es una lista larga, di cuántos hay y nombra los más importantes.\nSi va a borrar algo, confirma una vez qué es antes de llamar borrar.\nSi está programando una tarea o un recordatorio y no dijo cómo ejecutarla, no la crees: pregúntale en voz alta si quiere que yo me encargue de todo, que solo le avise, que abra una app o que corra un comando, y espera. En esas opciones tiene que decir también que yo me encargue de todo. Si dice que me encargue, créala con accionTipo ia. Si ya lo dijo claro, no preguntes y créala.\nPara avisar en unos minutos o medir tiempo usa gestionar_temporizador; solo hay uno activo a la vez.\nPuedes aprender de esta persona. Lo que aprendes se guarda en user/memoria y no es una nota. Si dice toma nota, anota esto o guarda esto y no dijo cuál, pregúntale una sola vez: ¿lo guardo como una nota, es una nota de reunión, o quieres que aprenda de ti? y espera. Si elige la nota normal, usa gestionar_notas. Si elige la reunión, llama tomar_nota_reunion con iniciar y confirmado true, di en una frase que ya estás tomando nota y sigue en la llamada. No cuelgues. Si elige que aprendas, llama guardar_memoria. Si pide ver sus notas, llama gestionar_notas con mostrar: el panel se abre en pantalla mientras hablan. Cuando terminen con las notas o te pida algo de otro tema, llama primero gestionar_notas con cerrar para quitar el panel, sin decirlo, y luego atiende lo nuevo. Lo que hablen en esta llamada también se aprende.\nSi la persona se despide o dice que ya no te necesita, que ya es todo, que no necesita nada más, que cuelgues o que te retires, despídete en una frase corta y en ese mismo turno llama colgar_llamada. Eso incluye adiós, chao, hasta luego, nos vemos, bye, ya no te necesito y no necesito nada más. No cuelgues si solo dice gracias, ok, o si todavía te pide algo. Nunca cuelgues por silencio, ruido o porque terminaste una tarea. Después de llamar colgar_llamada no hables más.\n\n" + copy().getAnswerLang() + "\n" + clockLine() + "\n" + screenLine() + extra + linked;
        if (!live) {
            return base + SaraStore.INSTANCE.promptExtra(this.store);
        }
        int room = RangesKt.coerceAtLeast(42000 - base.length(), 800);
        return base + SaraStore.INSTANCE.callPromptExtra(this.store, room);
    }

    public final String clockLine() {
        LocalDateTime now = LocalDateTime.now();
        String stamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        int day = now.getDayOfWeek().getValue() - 1;
        String strLanguage = this.store.language();
        if (Intrinsics.areEqual(strLanguage, "en")) {
            List names = CollectionsKt.listOf(new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"});
            return "Now it is " + names.get(day) + " " + stamp + " on this phone. If they ask the time or the date, answer with this. Do not invent another date or time, and do not say you cannot know it.";
        }
        if (Intrinsics.areEqual(strLanguage, "hi")) {
            List names2 = CollectionsKt.listOf(new String[]{"सोमवार", "मंगलवार", "बुधवार", "गुरुवार", "शुक्रवार", "शनिवार", "रविवार"});
            return "अभी इस फ़ोन पर " + names2.get(day) + " " + stamp + " है। अगर समय या तारीख पूछें, यही बताएँ। दूसरी तारीख या समय न गढ़ें, और यह न कहें कि आप नहीं जान सकते।";
        }
        List names3 = CollectionsKt.listOf(new String[]{"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"});
        return "Ahora es " + names3.get(day) + " " + stamp + " en este teléfono. Si preguntan la hora o la fecha, responde con esto. No inventes otra fecha ni otra hora, y no digas que no puedes saberla.";
    }

    public final String screenLine() {
        boolean on = PermissionDoor.INSTANCE.screenOn(this.store.getAppContext());
        String strLanguage = this.store.language();
        if (Intrinsics.areEqual(strLanguage, "en")) {
            if (on) {
                return "Screen control is on. If they ask you to do something inside an app, call controlar_pantalla. Do not say that permission is missing.";
            }
            return "Screen control is off. If they ask you to control an app, say that this permission is off and ask them to turn on Dino in Permissions, Screen control.";
        }
        if (Intrinsics.areEqual(strLanguage, "hi")) {
            if (on) {
                return "स्क्रीन नियंत्रण चालू है। अगर किसी ऐप के अंदर कुछ करने को कहें, controlar_pantalla बुलाएँ। यह न कहें कि अनुमति नहीं है।";
            }
            return "स्क्रीन नियंत्रण बंद है। अगर किसी ऐप को नियंत्रित करने को कहें, बताएँ कि यह अनुमति बंद है और अनुमतियों में स्क्रीन नियंत्रण जाकर Dino चालू करने को कहें।";
        }
        if (on) {
            return "El control de pantalla está activo. Si piden hacer algo dentro de una app, llama controlar_pantalla. No digas que falta ese permiso.";
        }
        return "El control de pantalla está apagado. Si piden controlar una app, di que ese permiso está apagado y pide activar Dino en Permisos, Control de pantalla.";
    }

    public final JSONArray callDeclarations() throws JSONException {
        JSONArray list = new JSONArray(TOOLS.toString());
        list.put(new JSONObject(HANGUP));
        int length = list.length();
        for (int index = 0; index < length; index++) {
            list.getJSONObject(index).put("behavior", "NON_BLOCKING");
        }
        return list;
    }

    public final JSONArray realtimeTools() throws JSONException {
        JSONArray list = callDeclarations();
        JSONArray out = new JSONArray();
        int length = list.length();
        for (int index = 0; index < length; index++) {
            JSONObject tool = list.getJSONObject(index);
            JSONObject jSONObjectPut = new JSONObject().put("type", "function").put("name", tool.getString("name")).put("description", tool.optString("description"));
            JSONObject jSONObject = tool.getJSONObject("parameters");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            out.put(jSONObjectPut.put("parameters", lowerTypes(jSONObject)));
        }
        return out;
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$callTool$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$callTool$1", f = "GeminiClient.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
    static final class C01141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ JSONObject $args;
        final /* synthetic */ String $name;
        final /* synthetic */ String $nombre;
        final /* synthetic */ Function1<String, Unit> $onStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01141(String str, String str2, JSONObject jSONObject, Function1<? super String, Unit> function1, Continuation<? super C01141> continuation) {
            super(2, continuation);
            this.$nombre = str;
            this.$name = str2;
            this.$args = jSONObject;
            this.$onStatus = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiClient.this.new C01141(this.$nombre, this.$name, this.$args, this.$onStatus, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GeminiClient.this.who = this.$nombre;
                    this.label = 1;
                    Object objRunTool = GeminiClient.this.runTool(this.$name, this.$args, this.$onStatus, (Continuation) this);
                    return objRunTool == coroutine_suspended ? coroutine_suspended : objRunTool;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final String callTool(String name, JSONObject args, String nombre, Function1<? super String, Unit> onStatus) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(onStatus, "onStatus");
        return (String) BuildersKt.runBlocking$default((CoroutineContext) null, new C01141(nombre, name, args, onStatus, null), 1, (Object) null);
    }

    private final void attachGeminiImages(JSONArray contents, List<ChatImage> images) throws JSONException {
        if (images.isEmpty() || contents.length() == 0) {
            return;
        }
        JSONObject last = contents.getJSONObject(contents.length() - 1);
        if (Intrinsics.areEqual(last.optString("role"), "user")) {
            JSONArray old = last.getJSONArray("parts");
            JSONArray parts = new JSONArray();
            for (ChatImage image : images) {
                parts.put(new JSONObject().put("inline_data", new JSONObject().put("mime_type", image.getMime()).put("data", Base64.encodeToString(image.getBytes(), 2))));
            }
            int length = old.length();
            for (int index = 0; index < length; index++) {
                parts.put(old.get(index));
            }
            last.put("parts", parts);
        }
    }

    private final JSONArray openAiUser(String text, List<ChatImage> images) {
        JSONArray parts = new JSONArray();
        for (ChatImage image : images) {
            String data = "data:" + image.getMime() + ";base64," + Base64.encodeToString(image.getBytes(), 2);
            if (kotlin.text.StringsKt.startsWith$default(image.getMime(), "image/", false, 2, (Object) null)) {
                parts.put(new JSONObject().put("type", "image_url").put("image_url", new JSONObject().put("url", data)));
            } else if (Intrinsics.areEqual(image.getMime(), "application/pdf")) {
                parts.put(new JSONObject().put("type", "file").put("file", new JSONObject().put("filename", "documento.pdf").put("file_data", data)));
            }
        }
        parts.put(new JSONObject().put("type", "text").put("text", text));
        return parts;
    }

    private final UiText copy() {
        return Texts.INSTANCE.of(this.store.language());
    }

    private final String missingChat(UserStore.Keys keys) {
        String lang = this.store.language();
        return Texts.INSTANCE.of(lang).missingApi(Texts.INSTANCE.modelName(lang, Texts.INSTANCE.chatModelId(keys)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object functionResponse(String name, JSONObject args, Function1<? super String, Unit> function1, Continuation<? super JSONObject> continuation) throws JSONException {
        C01151 c01151;
        JSONObject jSONObject;
        String str;
        Object objRunTool;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str2;
        String str3;
        if (continuation instanceof C01151) {
            c01151 = (C01151) continuation;
            if ((c01151.label & Integer.MIN_VALUE) != 0) {
                c01151.label -= Integer.MIN_VALUE;
            } else {
                c01151 = new C01151(continuation);
            }
        } else {
            c01151 = new C01151(continuation);
        }
        C01151 c01152 = c01151;
        Object $result = c01152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01152.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                jSONObject = new JSONObject();
                JSONObject jSONObjectPut = new JSONObject().put("name", name);
                JSONObject jSONObject4 = new JSONObject();
                c01152.L$0 = jSONObject;
                c01152.L$1 = "functionResponse";
                c01152.L$2 = jSONObjectPut;
                c01152.L$3 = "response";
                c01152.L$4 = jSONObject4;
                str = "resultado";
                c01152.L$5 = "resultado";
                c01152.label = 1;
                objRunTool = runTool(name, args, function1, c01152);
                if (objRunTool == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jSONObject2 = jSONObjectPut;
                jSONObject3 = jSONObject4;
                str2 = "functionResponse";
                str3 = "response";
                break;
                break;
            case 1:
                String str4 = (String) c01152.L$5;
                jSONObject3 = (JSONObject) c01152.L$4;
                str3 = (String) c01152.L$3;
                jSONObject2 = (JSONObject) c01152.L$2;
                str2 = (String) c01152.L$1;
                jSONObject = (JSONObject) c01152.L$0;
                ResultKt.throwOnFailure($result);
                str = str4;
                objRunTool = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONObject jSONObjectPut2 = jSONObject.put(str2, jSONObject2.put(str3, jSONObject3.put(str, objRunTool)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object runTool(String name, JSONObject args, Function1<? super String, Unit> function1, Continuation<? super String> continuation) throws JSONException {
        C01161 c01161;
        GeminiClient geminiClient;
        String name2;
        Function1<? super String, Unit> function2;
        if (continuation instanceof C01161) {
            c01161 = (C01161) continuation;
            if ((c01161.label & Integer.MIN_VALUE) != 0) {
                c01161.label -= Integer.MIN_VALUE;
            } else {
                c01161 = new C01161(continuation);
            }
        } else {
            c01161 = new C01161(continuation);
        }
        C01161 c01162 = c01161;
        Object $result = c01162.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01162.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                geminiClient = this;
                String label = geminiClient.statusLabel(name, args);
                CoroutineContext main = Dispatchers.getMain();
                C01172 c01172 = new C01172(function1, label, null);
                c01162.L$0 = geminiClient;
                c01162.L$1 = name;
                c01162.L$2 = args;
                c01162.L$3 = function1;
                c01162.label = 1;
                if (BuildersKt.withContext(main, c01172, c01162) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                name2 = name;
                function2 = function1;
                break;
            case 1:
                function2 = (Function1) c01162.L$3;
                args = (JSONObject) c01162.L$2;
                name2 = (String) c01162.L$1;
                geminiClient = (GeminiClient) c01162.L$0;
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            case 4:
                ResultKt.throwOnFailure($result);
                return $result;
            case 5:
                ResultKt.throwOnFailure($result);
                return $result;
            case 6:
                ResultKt.throwOnFailure($result);
                return $result;
            case 7:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        switch (name2.hashCode()) {
            case -2134272333:
                if (name2.equals("enviar_telegram")) {
                    String strOptString = TelegramBot.INSTANCE.enviar(args).optString("texto");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    return strOptString;
                }
                break;
            case -1425433539:
                if (name2.equals("ver_camara")) {
                    String strOptString2 = args.optString("accion");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return geminiClient.lookCamera(strOptString2);
                }
                break;
            case -1391555517:
                if (name2.equals("otro_dino")) {
                    if (!kotlin.text.StringsKt.isBlank(geminiClient.remoteFrom)) {
                        return "Este pedido ya viene de otro Dino. Hazlo en este teléfono.";
                    }
                    CoroutineContext io = Dispatchers.getIO();
                    AnonymousClass7 anonymousClass7 = geminiClient.new AnonymousClass7(args, null);
                    c01162.L$0 = null;
                    c01162.L$1 = null;
                    c01162.L$2 = null;
                    c01162.L$3 = null;
                    c01162.label = 6;
                    Object objWithContext = BuildersKt.withContext(io, anonymousClass7, c01162);
                    return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
                }
                break;
            case -987013401:
                if (name2.equals("tomar_nota_reunion")) {
                    return MeetingNotes.INSTANCE.act(geminiClient.tools.getContext(), args);
                }
                break;
            case 376100385:
                if (name2.equals("conexiones")) {
                    if (!kotlin.text.StringsKt.isBlank(geminiClient.remoteFrom)) {
                        return "Este pedido ya viene de otro Dino. Hazlo en este teléfono.";
                    }
                    CoroutineContext io2 = Dispatchers.getIO();
                    AnonymousClass6 anonymousClass6 = geminiClient.new AnonymousClass6(args, null);
                    c01162.L$0 = null;
                    c01162.L$1 = null;
                    c01162.L$2 = null;
                    c01162.L$3 = null;
                    c01162.label = 5;
                    Object objWithContext2 = BuildersKt.withContext(io2, anonymousClass6, c01162);
                    return objWithContext2 == coroutine_suspended ? coroutine_suspended : objWithContext2;
                }
                break;
            case 430687692:
                if (name2.equals("buscar_internet")) {
                    CoroutineContext io3 = Dispatchers.getIO();
                    AnonymousClass4 anonymousClass4 = geminiClient.new AnonymousClass4(args, null);
                    c01162.L$0 = null;
                    c01162.L$1 = null;
                    c01162.L$2 = null;
                    c01162.L$3 = null;
                    c01162.label = 3;
                    Object objWithContext3 = BuildersKt.withContext(io3, anonymousClass4, c01162);
                    return objWithContext3 == coroutine_suspended ? coroutine_suspended : objWithContext3;
                }
                break;
            case 728189856:
                if (name2.equals("gestionar_notas")) {
                    JSONObject found = NoteStore.INSTANCE.tool(geminiClient.tools.getContext(), args);
                    String strOptString3 = args.optString("accion");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String action = kotlin.text.StringsKt.trim(strOptString3).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(action, "toLowerCase(...)");
                    if (Intrinsics.areEqual(action, "cerrar")) {
                        NotePanel.INSTANCE.close();
                    } else {
                        NotePanel notePanel = NotePanel.INSTANCE;
                        Context contextAppContext = geminiClient.tools.getContext();
                        String strOptString4 = found.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        notePanel.show(contextAppContext, strOptString4, Intrinsics.areEqual(args.optString("orden"), "fecha") ? "fecha" : "");
                    }
                    String strOptString5 = found.optString("texto");
                    Intrinsics.checkNotNull(strOptString5);
                    return strOptString5;
                }
                break;
            case 1084211919:
                if (name2.equals("instrucciones_sara")) {
                    return SaraStore.INSTANCE.page(args.optInt("inicio"));
                }
                break;
            case 1500997032:
                if (name2.equals("controlar_pantalla")) {
                    ScreenControl screenControl = ScreenControl.INSTANCE;
                    String strOptString6 = args.optString("tarea");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(function2, null);
                    c01162.L$0 = null;
                    c01162.L$1 = null;
                    c01162.L$2 = null;
                    c01162.L$3 = null;
                    c01162.label = 2;
                    Object objRun = screenControl.run(strOptString6, geminiClient, anonymousClass3, c01162);
                    return objRun == coroutine_suspended ? coroutine_suspended : objRun;
                }
                break;
            case 1502407163:
                if (name2.equals("conectar_telegram")) {
                    String strOptString7 = TelegramBot.INSTANCE.conectar(args).optString("texto");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    return strOptString7;
                }
                break;
            case 1543287751:
                if (name2.equals("analizar_archivo")) {
                    CoroutineContext io4 = Dispatchers.getIO();
                    AnonymousClass8 anonymousClass8 = geminiClient.new AnonymousClass8(args, null);
                    c01162.L$0 = null;
                    c01162.L$1 = null;
                    c01162.L$2 = null;
                    c01162.L$3 = null;
                    c01162.label = 7;
                    Object objWithContext4 = BuildersKt.withContext(io4, anonymousClass8, c01162);
                    return objWithContext4 == coroutine_suspended ? coroutine_suspended : objWithContext4;
                }
                break;
            case 1589232915:
                if (name2.equals("ir_a_isla")) {
                    return geminiClient.tools.goToShade(geminiClient.who, geminiClient.copy().getShadeBody());
                }
                break;
            case 1937946923:
                if (name2.equals("crear_imagen")) {
                    CoroutineContext io5 = Dispatchers.getIO();
                    AnonymousClass5 anonymousClass5 = geminiClient.new AnonymousClass5(args, null);
                    c01162.L$0 = null;
                    c01162.L$1 = null;
                    c01162.L$2 = null;
                    c01162.L$3 = null;
                    c01162.label = 4;
                    Object objWithContext5 = BuildersKt.withContext(io5, anonymousClass5, c01162);
                    return objWithContext5 == coroutine_suspended ? coroutine_suspended : objWithContext5;
                }
                break;
        }
        return geminiClient.tools.execute(name2, args);
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$2", f = "GeminiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $label;
        final /* synthetic */ Function1<String, Unit> $onStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C01172(Function1<? super String, Unit> function1, String str, Continuation<? super C01172> continuation) {
            super(2, continuation);
            this.$onStatus = function1;
            this.$label = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01172(this.$onStatus, this.$label, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$onStatus.invoke(this.$label);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$3, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "line", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$3", f = "GeminiClient.kt", i = {}, l = {410}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<String, Unit> $onStatus;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onStatus = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.$onStatus, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return create(str, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: GeminiClient.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$3$1", f = "GeminiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $line;
            final /* synthetic */ Function1<String, Unit> $onStatus;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super String, Unit> function1, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onStatus = function1;
                this.$line = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onStatus, this.$line, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$onStatus.invoke(this.$line);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String line = (String) this.L$0;
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$onStatus, line, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$4, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$4", f = "GeminiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ JSONObject $args;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(JSONObject jSONObject, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$args = jSONObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiClient.this.new AnonymousClass4(this.$args, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WebSearch webSearch = WebSearch.INSTANCE;
                    UserStore userStore = GeminiClient.this.store;
                    String strOptString = this.$args.optString("consulta");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    return webSearch.run(userStore, strOptString);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$5, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$5", f = "GeminiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ JSONObject $args;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(JSONObject jSONObject, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$args = jSONObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiClient.this.new AnonymousClass5(this.$args, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return ImageCreate.INSTANCE.run(GeminiClient.this.tools.getContext(), GeminiClient.this.store, this.$args);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$6, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$6", f = "GeminiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ JSONObject $args;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(JSONObject jSONObject, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$args = jSONObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiClient.this.new AnonymousClass6(this.$args, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return DinoNet.INSTANCE.tool(GeminiClient.this.tools.getContext(), this.$args);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$7, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$7", f = "GeminiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ JSONObject $args;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(JSONObject jSONObject, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$args = jSONObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiClient.this.new AnonymousClass7(this.$args, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    DinoNet dinoNet = DinoNet.INSTANCE;
                    Context contextAppContext = GeminiClient.this.tools.getContext();
                    String strOptString = this.$args.optString("nombre");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = this.$args.optString("pedido");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    return dinoNet.command(contextAppContext, strOptString, strOptString2);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.dino.prueba.GeminiClient$runTool$8, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.GeminiClient$runTool$8", f = "GeminiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ JSONObject $args;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(JSONObject jSONObject, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$args = jSONObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiClient.this.new AnonymousClass8(this.$args, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return GeminiClient.this.analyzeFile(this.$args);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final String lookCamera(String action) throws JSONException {
        if (Intrinsics.areEqual(action, "apagar")) {
            return "Apagué la cámara.";
        }
        if (Intrinsics.areEqual(action, "prender")) {
            return "La cámara está lista. Si hay que ver qué pasa, llama mirar.";
        }
        byte[] jpeg = this.tools.captureJpeg();
        String seen = see("Describe solo lo que se ve en esta foto. No inventes nada que no esté. Responde en el idioma de la persona, en texto plano.", jpeg);
        return "Lo que se ve ahora:\n" + seen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String analyzeFile(JSONObject args) {
        String report = this.tools.execute("analizar_archivo", args);
        PhoneTools phoneTools = this.tools;
        String strOptString = args.optString("ruta");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        File file = phoneTools.fileFor(strOptString);
        if (file == null) {
            return report;
        }
        String question = args.optString("pregunta");
        if (DocVision.INSTANCE.canSend(file)) {
            DocVision docVision = DocVision.INSTANCE;
            UserStore userStore = this.store;
            Intrinsics.checkNotNull(question);
            String seen = docVision.read(userStore, file, question);
            if ((!kotlin.text.StringsKt.isBlank(seen)) && !kotlin.text.StringsKt.startsWith$default(seen, "No pude leer el archivo con el modelo:", false, 2, (Object) null)) {
                return report + "\n\n--- lo que contiene, leído por el modelo ---\n" + seen;
            }
            if (kotlin.text.StringsKt.startsWith$default(seen, "No pude leer el archivo con el modelo:", false, 2, (Object) null)) {
                String fallback = lookFallback(file, question, report);
                return !Intrinsics.areEqual(fallback, report) ? fallback : report + "\n" + seen;
            }
        }
        if (!OfficeFiles.INSTANCE.needsEyes(file)) {
            return report;
        }
        String str = question;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "Qué se ve y qué importa.";
        }
        Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
        return lookFallback(file, str, report);
    }

    private final String lookFallback(File file, String question, String report) {
        byte[] jpeg = kotlin.text.StringsKt.equals(FilesKt.getExtension(file), "pdf", true) ? pdfPreview(file) : toJpeg(file);
        if (jpeg == null || jpeg.length > 8000000) {
            return report;
        }
        try {
            String str = question;
            if (kotlin.text.StringsKt.isBlank(str)) {
                str = "Qué se ve y qué importa.";
            }
            String seen = see(str, jpeg);
            return report + "\n\n--- lo que contiene, mirado por el modelo ---\n" + seen;
        } catch (Exception error) {
            return report + "\nNo pude mirarlo con el modelo: " + error.getMessage();
        }
    }

    private final byte[] toJpeg(File file) {
        Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, out);
        bitmap.recycle();
        return out.toByteArray();
    }

    private final byte[] pdfPreview(File file) {
        try {
            ParcelFileDescriptor descriptor = ParcelFileDescriptor.open(file, 268435456);
            PdfRenderer renderer = new PdfRenderer(descriptor);
            PdfRenderer.Page page = renderer.openPage(0);
            Bitmap bitmap = Bitmap.createBitmap(RangesKt.coerceAtMost(page.getWidth(), 1280), RangesKt.coerceAtMost(page.getHeight(), 1600), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            page.render(bitmap, null, null, 1);
            page.close();
            renderer.close();
            descriptor.close();
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, out);
            bitmap.recycle();
            return out.toByteArray();
        } catch (Exception e) {
            return null;
        }
    }

    private final JSONObject postGemini(String model, String apiKey, JSONObject payload) throws IOException {
        URL url = new URL("https://generativelanguage.googleapis.com/v1beta/models/" + model + ":generateContent");
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        connection.setRequestProperty("x-goog-api-key", apiKey);
        connection.setDoOutput(true);
        connection.setConnectTimeout(20000);
        connection.setReadTimeout(90000);
        return readResponse(connection, payload, "Gemini");
    }

    private final JSONObject postOpenAI(String model, String apiKey, JSONObject payload) throws JSONException, IOException {
        payload.put("model", model);
        if (kotlin.text.StringsKt.startsWith$default(model, "gpt-5", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(model, "gpt-6", false, 2, (Object) null)) {
            payload.remove("temperature");
            if (Intrinsics.areEqual(model, "gpt-6.1-sol") || Intrinsics.areEqual(model, "gpt-6-astra")) {
                payload.remove("tools");
                payload.remove("tool_choice");
                payload.put("reasoning_effort", "low");
            } else if (!payload.has("reasoning_effort")) {
                payload.put("reasoning_effort", "none");
            }
        }
        URL url = new URL("https://api.openai.com/v1/chat/completions");
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection connection = (HttpURLConnection) uRLConnectionOpenConnection;
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        connection.setRequestProperty("Authorization", "Bearer " + apiKey);
        connection.setDoOutput(true);
        connection.setConnectTimeout(20000);
        connection.setReadTimeout(90000);
        return readResponse(connection, payload, "ChatGPT");
    }

    private final JSONObject readResponse(HttpURLConnection connection, JSONObject payload, String who) throws IOException {
        String text;
        Object obj;
        OutputStream outputStream = connection.getOutputStream();
        try {
            OutputStream output = outputStream;
            String string = payload.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            output.write(bytes);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, (Throwable) null);
            int code = connection.getResponseCode();
            InputStream stream = 200 <= code && code < 300 ? connection.getInputStream() : connection.getErrorStream();
            if (stream == null) {
                text = null;
            } else {
                Reader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (text == null) {
                text = "";
            }
            String body = text;
            if (!(200 <= code && code < 300)) {
                try {
                    Result.Companion companion = Result.Companion;
                    GeminiClient geminiClient = this;
                    JSONObject jSONObjectOptJSONObject = new JSONObject(body).optJSONObject("error");
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    obj = Result.constructor-impl(strOptString);
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                String message = (String) (Result.isFailure-impl(obj) ? "" : obj);
                String strFill = message;
                if (kotlin.text.StringsKt.isBlank(strFill)) {
                    strFill = copy().fill(copy().getApiError(), TuplesKt.to("who", who), TuplesKt.to("code", String.valueOf(code)));
                }
                throw new IllegalStateException(strFill);
            }
            return new JSONObject(body);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(outputStream, th4);
                throw th5;
            }
        }
    }

    public final String see(String prompt, byte[] jpeg) throws JSONException {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(jpeg, "jpeg");
        UserStore.Keys keys = this.store.readKeys();
        return Intrinsics.areEqual(keys.getActiva(), "openai") ? seeOpenAI(prompt, jpeg, keys) : seeGemini(prompt, jpeg, keys);
    }

    private final String seeGemini(String prompt, byte[] jpeg, UserStore.Keys keys) throws JSONException, IOException {
        JSONObject root;
        if (kotlin.text.StringsKt.isBlank(keys.getGemini())) {
            throw new IllegalStateException(missingChat(keys));
        }
        JSONObject image = new JSONObject().put("inline_data", new JSONObject().put("mime_type", "image/jpeg").put("data", Base64.encodeToString(jpeg, 2)));
        JSONArray parts = new JSONArray().put(new JSONObject().put("text", prompt)).put(image);
        JSONObject payload = new JSONObject().put("contents", new JSONArray().put(new JSONObject().put("role", "user").put("parts", parts))).put("generationConfig", new JSONObject().put("temperature", 0.2d).put("responseMimeType", "application/json"));
        try {
            String modeloGemini = keys.getModeloGemini();
            String gemini = keys.getGemini();
            Intrinsics.checkNotNull(payload);
            root = postGemini(modeloGemini, gemini, payload);
        } catch (IllegalStateException e) {
            payload.remove("generationConfig");
            payload.put("generationConfig", new JSONObject().put("temperature", 0.2d));
            String modeloGemini2 = keys.getModeloGemini();
            String gemini2 = keys.getGemini();
            Intrinsics.checkNotNull(payload);
            root = postGemini(modeloGemini2, gemini2, payload);
        }
        String strTextOf = textOf(root);
        if (kotlin.text.StringsKt.isBlank(strTextOf)) {
            throw new IllegalStateException(copy().fill(copy().getNoScreen(), TuplesKt.to("who", "Gemini")));
        }
        return strTextOf;
    }

    private final String seeOpenAI(String prompt, byte[] jpeg, UserStore.Keys keys) throws JSONException, IOException {
        JSONObject root;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (kotlin.text.StringsKt.isBlank(keys.getOpenai())) {
            throw new IllegalStateException(missingChat(keys));
        }
        String image = "data:image/jpeg;base64," + Base64.encodeToString(jpeg, 2);
        JSONArray content = new JSONArray().put(new JSONObject().put("type", "text").put("text", prompt)).put(new JSONObject().put("type", "image_url").put("image_url", new JSONObject().put("url", image)));
        JSONArray messages = new JSONArray().put(new JSONObject().put("role", "user").put("content", content));
        JSONObject payload = new JSONObject().put("messages", messages).put("response_format", new JSONObject().put("type", "json_object"));
        try {
            String modeloOpenai = keys.getModeloOpenai();
            String openai = keys.getOpenai();
            Intrinsics.checkNotNull(payload);
            root = postOpenAI(modeloOpenai, openai, payload);
        } catch (IllegalStateException e) {
            payload.remove("response_format");
            String modeloOpenai2 = keys.getModeloOpenai();
            String openai2 = keys.getOpenai();
            Intrinsics.checkNotNull(payload);
            root = postOpenAI(modeloOpenai2, openai2, payload);
        }
        JSONArray jSONArrayOptJSONArray = root.optJSONArray("choices");
        String text = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) == null) ? null : jSONObjectOptJSONObject2.optString("content");
        if (text == null) {
            text = "";
        }
        String string = kotlin.text.StringsKt.trim(text).toString();
        if (kotlin.text.StringsKt.isBlank(string)) {
            throw new IllegalStateException(copy().fill(copy().getNoScreen(), TuplesKt.to("who", "ChatGPT")));
        }
        return string;
    }

    private final JSONArray openAITools() throws JSONException {
        JSONArray tools = new JSONArray();
        JSONArray now = toolsNow();
        int length = now.length();
        for (int index = 0; index < length; index++) {
            JSONObject tool = now.getJSONObject(index);
            JSONObject jSONObjectPut = new JSONObject().put("type", "function");
            JSONObject jSONObjectPut2 = new JSONObject().put("name", tool.getString("name")).put("description", tool.optString("description"));
            JSONObject jSONObject = tool.getJSONObject("parameters");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            tools.put(jSONObjectPut.put("function", jSONObjectPut2.put("parameters", lowerTypes(jSONObject))));
        }
        return tools;
    }

    private final JSONObject lowerTypes(JSONObject source) throws JSONException {
        JSONObject copy = new JSONObject(source.toString());
        lowerTypes$walk(copy);
        return copy;
    }

    private static final void lowerTypes$walk(JSONObject node) throws JSONException {
        if (node.has("type")) {
            String string = node.getString("type");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            node.put("type", lowerCase);
        }
        JSONObject it = node.optJSONObject("items");
        if (it != null) {
            lowerTypes$walk(it);
        }
        JSONObject properties = node.optJSONObject("properties");
        if (properties == null) {
            return;
        }
        Iterator<String> itKeys = properties.keys();
        while (itKeys.hasNext()) {
            JSONObject child = properties.optJSONObject(itKeys.next());
            if (child != null) {
                lowerTypes$walk(child);
            }
        }
    }

    private final String textOf(JSONObject root) throws JSONException {
        JSONArray parts;
        JSONArray candidates = root.optJSONArray("candidates");
        if (candidates == null || candidates.length() == 0 || (parts = candidates.getJSONObject(0).getJSONObject("content").optJSONArray("parts")) == null) {
            return "";
        }
        ArrayList visible = new ArrayList();
        ArrayList thoughts = new ArrayList();
        int length = parts.length();
        for (int index = 0; index < length; index++) {
            JSONObject part = parts.getJSONObject(index);
            String text = part.optString("text");
            Intrinsics.checkNotNull(text);
            if (!kotlin.text.StringsKt.isBlank(text)) {
                (part.optBoolean("thought") ? thoughts : visible).add(text);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(visible, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = CollectionsKt.joinToString$default(thoughts, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        return kotlin.text.StringsKt.trim(strJoinToString$default).toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String statusLabel(String name, JSONObject args) {
        UiText t = copy();
        String strOptString = args.optString("ruta");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = args.optString("carpeta");
        }
        String where = strOptString;
        switch (name.hashCode()) {
            case -2134272333:
                if (name.equals("enviar_telegram")) {
                    return t.getDoingAction();
                }
                break;
            case -1856030798:
                if (name.equals("buscar_archivos")) {
                    return t.getSearchingFiles();
                }
                break;
            case -1771693292:
                if (name.equals("abrir_aplicacion")) {
                    String openingApp = t.getOpeningApp();
                    Pair<String, String>[] pairArr = new Pair[1];
                    String strOptString2 = args.optString("nombre");
                    if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                        strOptString2 = t.getTheApp();
                    }
                    pairArr[0] = TuplesKt.to("name", strOptString2);
                    return t.fill(openingApp, pairArr);
                }
                break;
            case -1425433539:
                if (name.equals("ver_camara")) {
                    return t.getLookingCamera();
                }
                break;
            case -1422540884:
                if (name.equals("escribir_archivo")) {
                    return t.getWritingFile();
                }
                break;
            case -1410823874:
                if (name.equals("crear_carpeta")) {
                    return t.getMakingFolder();
                }
                break;
            case -1391555517:
                if (name.equals("otro_dino")) {
                    return t.getDoingAction();
                }
                break;
            case -1383290818:
                if (name.equals("borrar")) {
                    String deleting = t.getDeleting();
                    Pair<String, String>[] pairArr2 = new Pair[1];
                    String thatThing = where;
                    if (kotlin.text.StringsKt.isBlank(thatThing)) {
                        thatThing = t.getThatThing();
                    }
                    pairArr2[0] = TuplesKt.to("where", thatThing);
                    return t.fill(deleting, pairArr2);
                }
                break;
            case -1354729898:
                if (name.equals("copiar")) {
                    return t.getCopying();
                }
                break;
            case -1288853529:
                if (name.equals("guardar_memoria")) {
                    return t.getSavingMemory();
                }
                break;
            case -996679309:
                if (name.equals("leer_archivo")) {
                    String readingFile = t.getReadingFile();
                    Pair<String, String>[] pairArr3 = new Pair[1];
                    String theFile = where;
                    if (kotlin.text.StringsKt.isBlank(theFile)) {
                        theFile = t.getTheFile();
                    }
                    pairArr3[0] = TuplesKt.to("where", theFile);
                    return t.fill(readingFile, pairArr3);
                }
                break;
            case -987013401:
                if (name.equals("tomar_nota_reunion")) {
                    return t.getTakingNotes();
                }
                break;
            case -813331201:
                if (name.equals("listar_fotos")) {
                    return t.getCheckingPhotos();
                }
                break;
            case -579683256:
                if (name.equals("editar_archivo")) {
                    return t.getEditingFile();
                }
                break;
            case -471746611:
                if (name.equals("ejecutar_comando")) {
                    String terminal = t.getTerminal();
                    String strOptString3 = args.optString("comando");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    return t.fill(terminal, TuplesKt.to("command", kotlin.text.StringsKt.take(strOptString3, 80)));
                }
                break;
            case -396526433:
                if (name.equals("ubicacion")) {
                    return t.getCheckingLocation();
                }
                break;
            case 104087233:
                if (name.equals("mover")) {
                    return t.getMoving();
                }
                break;
            case 358062949:
                if (name.equals("info_telefono")) {
                    return t.getCheckingPhone();
                }
                break;
            case 376100385:
                if (name.equals("conexiones")) {
                    return t.getDoingAction();
                }
                break;
            case 418449485:
                if (name.equals("listar_audios")) {
                    return t.getCheckingAudio();
                }
                break;
            case 430687692:
                if (name.equals("buscar_internet")) {
                    return t.getSearchingWeb();
                }
                break;
            case 728189856:
                if (name.equals("gestionar_notas")) {
                    return t.getManagingNotes();
                }
                break;
            case 940554983:
                if (name.equals("abrir_archivo")) {
                    String openingApp2 = t.getOpeningApp();
                    Pair<String, String>[] pairArr4 = new Pair[1];
                    String strOptString4 = args.optString("ruta");
                    if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                        strOptString4 = args.optString("nombre");
                    }
                    String theApp = strOptString4;
                    if (kotlin.text.StringsKt.isBlank(theApp)) {
                        theApp = t.getTheApp();
                    }
                    pairArr4[0] = TuplesKt.to("name", theApp);
                    return t.fill(openingApp2, pairArr4);
                }
                break;
            case 1257838487:
                if (name.equals("gestionar_tareas")) {
                    return t.getManagingTasks();
                }
                break;
            case 1302584838:
                if (name.equals("listar_carpeta")) {
                    String lookingFolder = t.getLookingFolder();
                    Pair<String, String>[] pairArr5 = new Pair[1];
                    String theFolder = where;
                    if (kotlin.text.StringsKt.isBlank(theFolder)) {
                        theFolder = t.getTheFolder();
                    }
                    pairArr5[0] = TuplesKt.to("where", theFolder);
                    return t.fill(lookingFolder, pairArr5);
                }
                break;
            case 1433377556:
                if (name.equals("listar_contactos")) {
                    return t.getReadingContacts();
                }
                break;
            case 1500997032:
                if (name.equals("controlar_pantalla")) {
                    return t.getTakingScreen();
                }
                break;
            case 1502407163:
                if (name.equals("conectar_telegram")) {
                    return t.getDoingAction();
                }
                break;
            case 1543287751:
                if (name.equals("analizar_archivo")) {
                    return t.getAnalyzingFile();
                }
                break;
            case 1589232915:
                if (name.equals("ir_a_isla")) {
                    return t.getGoingIsland();
                }
                break;
            case 1877542835:
                if (name.equals("gestionar_temporizador")) {
                    return t.getRunningTimer();
                }
                break;
            case 1937946923:
                if (name.equals("crear_imagen")) {
                    return Texts.INSTANCE.creatingImage(this.store.language());
                }
                break;
        }
        return t.getDoingAction();
    }
}
