# Spring Course - Giannini

## Descrizione
Progetto Spring Boot sviluppato nell'ambito del corso Spring.  
L'applicazione utilizza PostgreSQL e MongoDB come database e MockServer per simulare le risposte di servizi esterni.

## 1. Prerequisiti

Prima di avviare il progetto, assicurarsi di avere installato:

- DOCKER
- Docker Compose
- Un IDE compatibile con Spring Boot (es. IntelliJ IDEA)

## 2. Avvio dell'ambiente Docker

Per avviare l'ambiente di sviluppo, aprire un terminale nella directory principale del progetto ed eseguire:

```bash
docker compose up -d
```

Il comando si occupa di creare e avviare i container necessari al funzionamento dell'applicazione, tra cui:

- PostgreSQL
- MongoDB
- MockServer

Per verificare che i container siano stati avviati correttamente, eseguire:

```bash
docker compose ps
```

## 3. Configurazione MockServer

All'interno della directory `/mockServer/expectations` è presente il file `expectations.json`.

Questo file contiene le configurazioni delle expectation, ovvero le richieste HTTP che il MockServer è in grado di intercettare e le relative risposte da restituire.

Le expectation vengono caricate all'avvio del container.

### Aggiunta di una nuova expectation

Per aggiungere una nuova response al MockServer è possibile utilizzare una richiesta HTTP `PUT` verso l'endpoint `/mockserver/expectation`.

Di seguito un esempio eseguibile da terminale Windows (CMD):

```cmd
curl -X PUT http://localhost:1080/mockserver/expectation ^
-H "Content-Type: application/json" ^
-d "{\"httpRequest\":{\"method\":\"GET\",\"path\":\"/api/indirizzi/verifica\",\"queryStringParameters\":{\"cap\":[\"00000\"]}},\"httpResponse\":{\"statusCode\":200,\"headers\":{\"Content-Type\":[\"application/json\"]},\"body\":{\"cap\":\"00000\",\"comune\":null,\"valido\":false}}}"
```

L'esempio configura il MockServer affinché, in risposta a una richiesta `GET` verso `/api/indirizzi/verifica` con il parametro `cap=00000`, restituisca una risposta HTTP `200` con il relativo JSON.
Altrimenti prima del avvio del container docker, aggiungere all'interno del file `expectations.json`, il nuovo endpoint.

## 4. Avvio dell'applicazione

Dopo aver avviato correttamente i container Docker, è possibile avviare l'applicazione tramite la configurazione di esecuzione presente nella directory:

```text
/.run
```

Selezionare la configurazione:

```text
Run Dev.run.xml
```

ed eseguirla tramite il proprio IDE.

## 5. Documentazione degli endpoint

Sono disponibili due modalità per consultare ed eseguire le chiamate HTTP.

### Collection Bruno

All'interno della directory `/.bruno` è presente la collection Bruno, contenente le chiamate HTTP disponibili per testare gli endpoint dell'applicazione.

La collection include anche le chiamate dirette al MockServer.

### Swagger / OpenAPI

In alternativa, dopo aver avviato l'applicazione, è possibile consultare la documentazione interattiva degli endpoint tramite Swagger UI:

[http://localhost:8080/swagger-ui/index.html#/](http://localhost:8080/swagger-ui/index.html#/)

La documentazione OpenAPI permette di visualizzare le informazioni relative agli endpoint e, ove consentito dalla configurazione, di eseguire direttamente le richieste.

Se si preferisce avere il file json, è disponibile qui:

[http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## 6. Autenticazione e gestione utenti

Al primo avvio dell'applicazione è disponibile un utente amministratore preconfigurato:

| Campo | Valore |
|---|---|
| Username | `admin` |
| Password | `admin123` |
| Ruolo | `ADMIN` |

### Registrazione di nuovi utenti

È possibile creare nuovi utenti tramite l'endpoint:

```http
POST /api/auth/register
```

Gli utenti registrati tramite questo endpoint verranno creati con il ruolo `USER`.

L'utente amministratore iniziale è invece l'unico utente disponibile con ruolo `ADMIN`.