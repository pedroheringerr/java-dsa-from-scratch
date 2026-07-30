{
  description = "Java Devlopment Enviroment";

  inputs.nixpkgs.url = "github:NixOS/nixpkgs/nixpkgs-unstable";

  outputs =
    { self, nixpkgs }:
    let
      system = "x86_64-linux"; # Change to aarch64-darwin for Mac, etc.
      pkgs = nixpkgs.legacyPackages.${system};
    in
    {
      devShells.${system}.default = pkgs.mkShell {
        packages = with pkgs; [
          temurin-bin-21
          jdt-language-server
          google-java-format
        ];

        shellHook = ''
          export JAVA_HOME="${pkgs.temurin-bin-21}"
          echo "Java is ready for devlopment"
        '';
      };
    };
}
