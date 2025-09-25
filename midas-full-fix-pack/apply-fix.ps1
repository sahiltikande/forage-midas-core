param(
  [Parameter(Mandatory=$true)]
  [string]$RepoPath
)

Write-Host "Applying fix-pack to: $RepoPath" -ForegroundColor Cyan

if (-not (Test-Path $RepoPath)) {
  Write-Error "Repo path not found: $RepoPath"
  exit 1
}

# Ensure subfolders
New-Item -ItemType Directory -Force -Path (Join-Path $RepoPath ".mvn\wrapper") | Out-Null
New-Item -ItemType Directory -Force -Path (Join-Path $RepoPath "src\test\resources") | Out-Null

# Copy wrapper + props
Copy-Item ".\mvnw" -Destination $RepoPath -Force
Copy-Item ".\mvnw.cmd" -Destination $RepoPath -Force
Copy-Item ".\.mvn\wrapper\maven-wrapper.properties" -Destination (Join-Path $RepoPath ".mvn\wrapper") -Force

# Copy test properties
Copy-Item ".\src\test\resources\application.properties" -Destination (Join-Path $RepoPath "src\test\resources") -Force

Write-Host "Fixes copied. Now running TaskOneTests..." -ForegroundColor Green

Push-Location $RepoPath
try {
  .\mvnw -U -Dtest=TaskOneTests test
} finally {
  Pop-Location
}
