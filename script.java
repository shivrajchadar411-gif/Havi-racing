let player = document.getElementById("player");
let enemy = document.querySelector(".enemy");
let gameArea = document.getElementById("gameArea");

let playerLeft = 125;
let enemyTop = -100;
let enemyLeft = Math.floor(Math.random() * 250);

document.addEventListener("keydown", function(e){
    if(e.key === "ArrowLeft" && playerLeft > 0){
            playerLeft -= 20;
                }
                    if(e.key === "ArrowRight" && playerLeft < 250){
                            playerLeft += 20;
                                }
                                    player.style.left = playerLeft + "px";
                                    });

                                    function moveEnemy(){
                                        enemyTop += 5;
                                            enemy.style.top = enemyTop + "px";

                                                // Reset enemy
                                                    if(enemyTop > 500){
                                                            enemyTop = -100;
                                                                    enemyLeft = Math.floor(Math.random() * 250);
                                                                            enemy.style.left = enemyLeft + "px";
                                                                                }

                                                                                    // Collision detection
                                                                                        let playerRect = player.getBoundingClientRect();
                                                                                            let enemyRect = enemy.getBoundingClientRect();

                                                                                                if(
                                                                                                        playerRect.left < enemyRect.right &&
                                                                                                                playerRect.right > enemyRect.left &&
                                                                                                                        playerRect.top < enemyRect.bottom &&
                                                                                                                                playerRect.bottom > enemyRect.top
                                                                                                                                    ){
                                                                                                                                            alert("Game Over!");
                                                                                                                                                    enemyTop = -100;
                                                                                                                                                        }
                                                                                                                                                        }

                                                                                                                                                        setInterval(moveEnemy, 20);