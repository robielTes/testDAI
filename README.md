<a id="readme-top"></a>
# Caesar Cipher with Secret Word

The goal of this project is to build a command-line interface (CLI) application in Java that processes files using a custom Caesar cypher variant. The project serves as a practical exercise in Java IO operations, Maven project management, and the Picocli framework for building interactive CLI tools. It also emphasises collaborative development practices through a Git-based workflow to share and maintain code within a team.

For more detail [wiki](https://github.com/robielTes/heig-vd-dai-practical-work-1-bolomey-reynard-tesfazghi/wiki/Caesar-Cipher-with-Secret-Word#description).

## Versions

    - Java java 21.0.8-tem
    - Maven 3.9.11
    - picocli 4.7.6

## Folder structure

See the [folder structure](https://github.com/robielTes/heig-vd-dai-practical-work-1-bolomey-reynard-tesfazghi/blob/8-update-readme/%E2%80%8Efolder_structure.md) documentation.

## Clone the project

```
   git clone https://github.com/robielTes/heig-vd-dai-practical-work-1-bolomey-reynard-tesfazghi.git
   cd heig-vd-dai-practical-work-1-bolomey-reynard-tesfazghi
```


## Compile and run the CLI

Compile the project locally using the maven wrapper.

```
./mvnw clean package
```

## Run the CLI

Run the CLI without any arguments:

```sh
java -jar target/practical-work-1-bolomey-reynard-tesfazghi-1.0-SNAPSHOT.jar
```

```text
Missing required options: '--input=<input>', '--output=<output>', '--implementation=<implementation>'
Usage: practical-work-1-bolomey-reynard-tesfazghi-1.0-SNAPSHOT.jar [-hV] -i=<input> -m=<implementation> -o=<output> [COMMAND]
A small CLI project that encrypt & decrypt file Java IOs.
  -h, --help              Show this help message and exit.
  -i, --input=<input>     Path to input file.
  -m, --implementation=<implementation>
                          The implementation to use (possible values: TEXT, BUFFERED_TEXT).
  -o, --output=<output>   Path to output file.
  -V, --version           Print version information and exit.
Commands:
  encrypt  Encryption the input file using the secret word.
  decrypt  Decrypt the input file using the secret word.
```

Run the CLI with the encrypt command:

```
java -jar target/practical-work-1-bolomey-reynard-tesfazghi-1.0-SNAPSHOT.jar\
-i input.txt \
-o output.txt \
-m BUFFERED_TEXT \
encrypt milk
```

Run the CLI with the decrypt command:

```
java -jar target/practical-work-1-bolomey-reynard-tesfazghi-1.0-SNAPSHOT.jar\
-i output.txt \
-o input2.txt \
-m BUFFERED_TEXT \
decrypt milk
```

### See the results

Input file:

```text
$ cat input.txt
To live is to suffer, to drink of calamity and drown in anguish, to be tested and to toil, forevermore.
```

Encrypted file:

```text
$ cat output.txt
On idua dr qj oraeao, pl cnfij la yxgzifox xic amnsk hj vmcrdrd, sk wd qzrpby wky pl skfg, cjqaszqilmd.
```

Decrypted  file:

```text
$ cat input2.txt
To live is to suffer, to drink of calamity and drown in anguish, to be tested and to toil, forevermore.
```

## Contribute

Contributions are what make the open source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

If you have interested in contributing , check the [Contributing guide](https://github.com/robielTes/heig-vd-dai-practical-work-1-bolomey-reynard-tesfazghi/wiki/Contribute) For more detail.

Thank you in advance!

## Sources
[Useful sources & resources](https://github.com/robielTes/heig-vd-dai-practical-work-1-bolomey-reynard-tesfazghi/wiki/Source)
   
## License

Distributed under the Creative Commons. See [`LICENSE`](https://github.com/robielTes/heig-vd-dai-practical-work-1-bolomey-reynard-tesfazghi/blob/main/LICENSE.md) for more information.

## Contact

- [Bolomey Kym](https://github.com/k-bool)
- [Paul Reynard](https://github.com/reynardpaul)
- [Tesfazghi Robiel](https://github.com/robielTes)

  <p align="right"><a href="#readme-top">back to top</a></p>
