# Auto-corrector de mocks. Compila tu intento, lo corre y compara con el golden.
# Uso (desde aprendizaje/mocks/):
#   .\check.ps1 <mock> <ruta-a-tu-intento.java>
# Ej:
#   .\check.ps1 biblioteca C:\misintentos\MiBiblioteca.java
# Tu .java debe leer la ruta del archivo de datos desde args[0] (como la plantilla).
param(
    [Parameter(Mandatory=$true)][string]$mock,
    [Parameter(Mandatory=$true)][string]$attempt
)

$mocksDir = $PSScriptRoot
$dataMap = @{
    parking     = "tickets.txt";     gimnasio  = "membresias.txt"; aerolinea = "vuelos.txt";
    restaurante = "pedido.txt";      biblioteca = "recursos.txt";  rpg       = "escuadron.txt";
    banco       = "cuentas2.txt";    hotel     = "reservas.txt";   refugio   = "animales.txt"
}

if (-not $dataMap.ContainsKey($mock)) {
    Write-Host "Mock desconocido: $mock" -ForegroundColor Yellow
    Write-Host ("Opciones: " + (($dataMap.Keys | Sort-Object) -join ", "))
    exit 1
}

$solDir       = Join-Path $mocksDir "soluciones\$mock"
$data         = Join-Path $solDir $dataMap[$mock]
$esperadoFile = Join-Path $solDir "esperado.txt"
$entradaFile  = Join-Path $solDir "entrada.txt"

if (-not (Test-Path $attempt))      { Write-Host "No existe el archivo: $attempt" -ForegroundColor Red; exit 1 }
if (-not (Test-Path $esperadoFile)) { Write-Host "Falta golden: $esperadoFile" -ForegroundColor Red; exit 1 }

$item = Get-Item $attempt
$dir  = $item.DirectoryName
$cls  = $item.BaseName

Write-Host "Compilando $($item.Name) ..."
& javac $item.FullName
if ($LASTEXITCODE -ne 0) { Write-Host "ERROR de compilacion" -ForegroundColor Red; exit 1 }

Write-Host "Ejecutando (datos: $($dataMap[$mock]))..."
if (Test-Path $entradaFile) {
    $out = Get-Content $entradaFile -Raw | & java -cp $dir $cls $data
} else {
    $out = & java -cp $dir $cls $data
}

Get-ChildItem $dir -Filter *.class -ErrorAction SilentlyContinue | Remove-Item -Force -ErrorAction SilentlyContinue

$got = (@($out) -join "`n").Replace("`r", "").TrimEnd()
$exp = ((Get-Content $esperadoFile -Raw) -replace "`r", "").TrimEnd()

if ($got -eq $exp) {
    Write-Host "PASS  $mock  (salida identica al esperado)" -ForegroundColor Green
    exit 0
}

Write-Host "FAIL  $mock" -ForegroundColor Red
$gotLines = $got -split "`n"
$expLines = $exp -split "`n"
$max = [Math]::Max($gotLines.Count, $expLines.Count)
for ($i = 0; $i -lt $max; $i++) {
    $e = if ($i -lt $expLines.Count) { $expLines[$i] } else { "<no hay linea>" }
    $g = if ($i -lt $gotLines.Count) { $gotLines[$i] } else { "<no hay linea>" }
    if ($e -ne $g) {
        Write-Host ("  linea " + ($i + 1) + ":")
        Write-Host ("    esperado: $e") -ForegroundColor Green
        Write-Host ("    tu salida: $g") -ForegroundColor Red
    }
}
exit 1
