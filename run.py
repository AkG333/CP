# Import necessary libraries
import pandas as pd
import numpy as np
from sklearn.preprocessing import LabelEncoder, OneHotEncoder, StandardScaler
from sklearn.model_selection import train_test_split, cross_val_score
from sklearn.metrics import classification_report
from sklearn.linear_model import LogisticRegression
from sklearn.tree import DecisionTreeClassifier
from sklearn.ensemble import RandomForestClassifier, ExtraTreesClassifier, GradientBoostingClassifier, AdaBoostClassifier
from sklearn.svm import SVC
from sklearn.neighbors import KNeighborsClassifier
from sklearn.naive_bayes import GaussianNB
import xgboost as xgb
import lightgbm
from catboost import CatBoostClassifier
from imblearn.over_sampling import SMOTE
from sklearn.cluster import KMeans
import warnings
warnings.filterwarnings('ignore')

# Load the dataset
df = pd.read_csv(r"C:\Users\ACER.DESKTOP-G5EVCFN\Downloads\diabetes_dataset.csv")

# Drop unnecessary column
df.drop(columns='Unnamed: 0', inplace=True)

# Handle missing values in 'Alcohol_Consumption'
most_common = df['Alcohol_Consumption'].mode()[0]
df['Alcohol_Consumption'] = df['Alcohol_Consumption'].apply(lambda x: most_common if pd.isnull(x) else x)

# Create 'Age Group' column
df['Age Group'] = df['Age'].apply(lambda age:
    '20-29' if 20 <= age <= 29 else
    '30-39' if 30 <= age <= 39 else
    '40-49' if 40 <= age <= 49 else
    '50-59' if 50 <= age <= 59 else
    '60-69' if 60 <= age <= 69 else
    '70-79' if 70 <= age <= 79 else
    'Under 20' if age < 20 else
    '80+')

# Define numeric and categorical columns
numeric_cols = df.select_dtypes(include=['int64', 'float64']).columns.tolist()
categorical_cols = df.select_dtypes(include=['object', 'category', 'bool']).columns.tolist()

# Separate nominal and ordinal categorical columns
nominal_cols = [col for col in categorical_cols if col != 'Age Group']
ordinal_cols = ['Age Group']

# Preprocessing: One-Hot Encoding for nominal categorical variables
ohe = OneHotEncoder(sparse_output=False, drop='first')
encoded_nominal = pd.DataFrame(
    ohe.fit_transform(df[nominal_cols]),
    columns=ohe.get_feature_names_out(nominal_cols)
)
df = pd.concat([df.drop(nominal_cols, axis=1), encoded_nominal], axis=1)

# Preprocessing: Label Encoding for ordinal categorical variable (Age Group)
le = LabelEncoder()
df['Age Group'] = le.fit_transform(df['Age Group'])

# Preprocessing: Scale numerical features
scaler = StandardScaler()
df[numeric_cols] = scaler.fit_transform(df[numeric_cols])

# Apply KMeans Clustering to create pseudo-labels
temp_scaled = df.drop(columns=['Outcome'], errors='ignore')  # In case Outcome is already there
kmeans = KMeans(n_clusters=2, random_state=42)
df['Outcome'] = kmeans.fit_predict(temp_scaled)

# Show cluster-based label distribution
print("Cluster-based label (Outcome) distribution:")
print(df['Outcome'].value_counts())

# Prepare features and labels
y = df['Outcome']
X = df.drop('Outcome', axis=1)
print(df.head())
# Classification function with SMOTE
def classify(model, X, y):
    # Split data
    X_tr, X_te, y_tr, y_te = train_test_split(X, y, test_size=0.30, random_state=42)
   
    # Apply SMOTE to training data
    smote = SMOTE(random_state=42)
    X_tr_resampled, y_tr_resampled = smote.fit_resample(X_tr, y_tr)
   
    # Train model
    model.fit(X_tr_resampled, y_tr_resampled)
   
    # Evaluate on test set
    y_pred = model.predict(X_te)
    print(f"\nTest Accuracy ({model.__class__.__name__}): {model.score(X_te, y_te) * 100:.2f}%")
    print("Classification Report:\n", classification_report(y_te, y_pred))
   
    # Cross-validation on original data
    acc_scores = cross_val_score(model, X, y, cv=5)
    print("CV Accuracy Score:", np.mean(acc_scores) * 100)
    f1_scores = cross_val_score(model, X, y, cv=5, scoring='f1_macro')
    print("F1 Macro Score:", np.mean(f1_scores))
    print("\n" + "="*50 + "\n")

# Run models
print("\nTesting ML Models on KMeans-based Outcome\n" + "="*50)

models = [
    LogisticRegression(),
    DecisionTreeClassifier(),
    RandomForestClassifier(),
    ExtraTreesClassifier(),
    xgb.XGBClassifier(),
    lightgbm.LGBMClassifier(),
    SVC(kernel='rbf', random_state=42),
    KNeighborsClassifier(n_neighbors=5),
    GaussianNB(),
    GradientBoostingClassifier(random_state=42),
    AdaBoostClassifier(random_state=42),
    CatBoostClassifier(verbose=0, random_state=42)
]

for model in models:
    classify(model, X, y)
