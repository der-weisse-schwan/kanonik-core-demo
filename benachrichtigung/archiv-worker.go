// Fictitious example: archive worker in Go (separate service).
package main

const jobTyp = "archive-application"

func main() {
	client := neuerClient()
	worker := client.NewJobWorker().JobType(jobTyp).Handler(archivieren).Open()
	defer worker.Close()
}
