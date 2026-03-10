from pdfminer.high_level import extract_text

skills = [
"java",
"sql",
"spring",
"python",
"aws",
"docker",
"microservices"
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


resume_text = extract_resume_text("sample_resume.pdf")

resume_skills = extract_skills(resume_text)

job_skills = ["java","sql","spring","aws"]

score = match_skills(resume_skills, job_skills)

print("Resume Skills:", resume_skills)

print("Job Skills:", job_skills)

print("Resume Score:", score)