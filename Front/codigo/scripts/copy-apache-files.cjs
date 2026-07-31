const fs = require('fs');
const path = require('path');

const projectRoot = path.resolve(__dirname, '..');
const sourceFile = path.join(projectRoot, 'public', '.htaccess');
const distRoot = path.join(projectRoot, 'dist', 'productos');
const browserRoot = path.join(distRoot, 'browser');

if (!fs.existsSync(sourceFile)) {
  console.warn(`No se encontró ${sourceFile}`);
  process.exit(0);
}

for (const targetDir of [distRoot, browserRoot]) {
  fs.copyFileSync(sourceFile, path.join(targetDir, '.htaccess'));
  console.log(`Archivo .htaccess copiado en ${targetDir}`);
}
