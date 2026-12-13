
def call() {

    echo "Starting Trivy filesystem security scan"

    sh '''
        trivy fs \
          --scanners vuln,secret \
          --severity LOW,MEDIUM,HIGH,CRITICAL \
          --format table \
          .
    '''

    echo "Trivy filesystem scan completed successfully"

}
