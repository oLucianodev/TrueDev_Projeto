function recuperarProdutos() {
      fetch("http://localhost:8080/produtos")
        .then(res => res.json())
        .then(conteudo => preencheLista(conteudo))
        .catch(erro => alert("Erro: " + erro));
    }

    function preencheLista(conteudo) {
      let strHtml = ``;

      for (let i = 0; i < conteudo.content.length; i++) {
        let produto = conteudo.content[i];

        strHtml += `
          <div class="row">
            <div class="col-12">
              <h4>${produto.nome}</h4>
              <p>${produto.descricao ?? ""}</p>
              <h5>R$ ${produto.preco}</h5>
              Categorias<br/>
        `;

        if (produto.categorias) {
          for (let j = 0; j < produto.categorias.length; j++) {
            let categ = produto.categorias[j];
            strHtml += `<a href="/buscacategoria?idCateg=${categ.id}">${categ.nome}</a><br/>`;
          }
        }

        strHtml += `
              <hr/>
            </div>
          </div>
        `;
      }

      document.getElementById("listaProdutos").innerHTML = strHtml;
    }



    function enviar(){
        let txtLogin = document.getElementById("txtlogin").value;
        let txtSenha = document.getElementById("txtSenha").value;
        let mensagem = {
            login:txtLogin,
            senha:txtSenha
        }
          let cabecalho = {
        method: "POST",
        body: JSON.stringify(mensagem),
        Headers: {
            "Content-type": "apllication/json"
        
        }
       

    }

  
    fetch ("http://localhost:8080/login", cabecalho)
    .then(res => trataLogin(res))
    .catch(erro => alert(erro));
     }

     function trataLogin(res){
        if (res.status === 200){
            alert("login bem sucedido")
            res.JSON().then(resp=> {
                localStorage.setItem("FlaToken", resp.token)

            });
        }
        else{
            alert("login falhou!")
        }
     }
