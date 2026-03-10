import sys
import pdfplumber

def extract_text_from_pdf(file_path):
    text = ""

    with pdfplumber.open(file_path) as pdf:
        for page in pdf.pages:
            text += page.extract_text()

    return text


if __name__ == "__main__":
    file_path = sys.argv[1]

    resume_text = extract_text_from_pdf(file_path)

    print("Resume Text Extracted Successfully")
    print(resume_text[:500])