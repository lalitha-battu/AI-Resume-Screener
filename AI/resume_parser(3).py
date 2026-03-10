from pdfminer.high_level import extract_text
import sys

skills = [
"java",
"sql",
"spring",
"python",
"aws",
"docker",
"microservices"
]

job_skills = [
"java",
"sql",
"spring",
"aws",
"docker"
]

def extract_resume_text(file_path):

    text = extract_text(file_path)

    return text


def extract_skills(text):

    found_skills = []

    for skill in skills:
        if skill in text.lower():
            found_skills.append(skill)

    return found_skills


def match_skills(resume_skills, job_skills):

    matched = set(resume_skills) & set(job_skills)

    score = (len(matched) / len(job_skills)) * 100

    return score


if __name__ == "__main__":

    file_path = sys.argv[1]

    resume_text = extract_resume_text(file_path)

    resume_skills = extract_skills(resume_text)

    score = match_skills(resume_skills, job_skills)

    print("\nDetected Skills:")
    print(resume_skills)

    print("\nJob Skills:")
    print(job_skills)

    print("\nResume Score:")
    print(score, "%")