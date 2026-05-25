import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Upload, Camera, FileText, CheckCircle2 } from 'lucide-react';
import { toast } from 'sonner';
import { Button } from '../components/ui/button';
import { Input } from '../components/ui/input';
import api from '../lib/api';
import React from 'react';

export function FileClaim() {
  const [step, setStep] = useState(1);
  const [loading, setLoading] = useState(false);
  const [claimData, setClaimData] = useState({
    policyId: '00000000-0000-0000-0000-000000000000', // Mock UUID
    type: 'AUTO_ACCIDENT',
    description: '',
    claimedAmount: '',
    incidentDate: '',
    incidentLocation: '',
  });
  
  const navigate = useNavigate();

  const handleNext = () => setStep(s => Math.min(s + 1, 3));
  const handleBack = () => setStep(s => Math.max(s - 1, 1));

  const handleSubmit = async () => {
    setLoading(true);
    try {
      // In a real scenario, policyId would be selected by the user from their active policies
      const payload = {
        ...claimData,
        claimedAmount: parseFloat(claimData.claimedAmount),
      };
      
      await api.post('/api/claims', payload);
      toast.success('Claim filed successfully! AI is analyzing your claim.');
      setStep(4); // Success step
    } catch (error) {
      toast.error('Failed to file claim. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-3xl mx-auto animate-in fade-in slide-in-from-bottom-4 duration-500">
      <div className="mb-8">
        <h1 className="text-3xl font-bold tracking-tight">File a New Claim</h1>
        <p className="text-muted-foreground mt-2">Follow the steps to submit your claim and get instant AI assessment.</p>
      </div>

      {step < 4 && (
        <div className="flex items-center justify-between mb-8 relative">
          <div className="absolute left-0 top-1/2 -translate-y-1/2 w-full h-1 bg-border -z-10"></div>
          <div className="absolute left-0 top-1/2 -translate-y-1/2 h-1 bg-primary -z-10 transition-all duration-300" style={{ width: `${(step - 1) * 50}%` }}></div>
          
          {[1, 2, 3].map(i => (
            <div key={i} className={`w-10 h-10 rounded-full flex items-center justify-center font-bold text-sm border-4 border-background transition-colors ${step >= i ? 'bg-primary text-primary-foreground' : 'bg-muted text-muted-foreground'}`}>
              {i}
            </div>
          ))}
        </div>
      )}

      <div className="bg-card border border-border rounded-xl p-8 shadow-sm">
        {step === 1 && (
          <div className="space-y-6">
            <h2 className="text-xl font-semibold">Incident Details</h2>
            
            <div className="grid grid-cols-2 gap-6">
              <div className="space-y-2">
                <label className="text-sm font-medium">Claim Type</label>
                <select 
                  className="flex h-10 w-full rounded-md border border-input bg-background px-3 py-2 text-sm focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring"
                  value={claimData.type}
                  onChange={e => setClaimData({...claimData, type: e.target.value})}
                >
                  <option value="AUTO_ACCIDENT">Auto Accident</option>
                  <option value="PROPERTY_DAMAGE">Property Damage</option>
                  <option value="MEDICAL">Medical Emergency</option>
                  <option value="THEFT">Theft</option>
                </select>
              </div>
              <div className="space-y-2">
                <label className="text-sm font-medium">Incident Date</label>
                <Input 
                  type="date" 
                  value={claimData.incidentDate}
                  onChange={e => setClaimData({...claimData, incidentDate: e.target.value})}
                />
              </div>
            </div>

            <div className="space-y-2">
              <label className="text-sm font-medium">Incident Location</label>
              <Input 
                placeholder="123 Main St, City" 
                value={claimData.incidentLocation}
                onChange={e => setClaimData({...claimData, incidentLocation: e.target.value})}
              />
            </div>

            <div className="space-y-2">
              <label className="text-sm font-medium">Description</label>
              <textarea 
                className="flex min-h-[120px] w-full rounded-md border border-input bg-background px-3 py-2 text-sm focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring resize-none"
                placeholder="Describe what happened in detail..."
                value={claimData.description}
                onChange={e => setClaimData({...claimData, description: e.target.value})}
              />
            </div>
            
            <div className="space-y-2">
              <label className="text-sm font-medium">Estimated Claim Amount ($)</label>
              <Input 
                type="number" 
                placeholder="0.00" 
                value={claimData.claimedAmount}
                onChange={e => setClaimData({...claimData, claimedAmount: e.target.value})}
              />
            </div>
          </div>
        )}

        {step === 2 && (
          <div className="space-y-6">
            <h2 className="text-xl font-semibold">Evidence & Documentation</h2>
            <p className="text-sm text-muted-foreground">Upload photos, videos, or documents to support your claim. Our AI will analyze them instantly.</p>
            
            <div className="border-2 border-dashed border-border rounded-xl p-12 text-center hover:bg-accent/50 transition-colors cursor-pointer group">
              <div className="inline-flex w-16 h-16 rounded-full bg-primary/10 items-center justify-center text-primary group-hover:scale-110 transition-transform mb-4">
                <Upload size={32} />
              </div>
              <h3 className="text-lg font-medium">Drag & drop files here</h3>
              <p className="text-sm text-muted-foreground mt-1">or click to browse from your device</p>
              <p className="text-xs text-muted-foreground mt-4">Supports JPG, PNG, PDF, MP4 (Max 50MB)</p>
            </div>
            
            <div className="flex items-center gap-4">
              <Button variant="outline" className="w-full">
                <Camera className="mr-2 h-4 w-4" /> Take Photo
              </Button>
              <Button variant="outline" className="w-full">
                <FileText className="mr-2 h-4 w-4" /> Upload Document
              </Button>
            </div>
          </div>
        )}

        {step === 3 && (
          <div className="space-y-6">
            <h2 className="text-xl font-semibold">Review & Submit</h2>
            
            <div className="bg-accent/50 rounded-lg p-6 space-y-4 border border-border">
              <div className="grid grid-cols-2 gap-4">
                <div>
                  <p className="text-sm text-muted-foreground">Type</p>
                  <p className="font-medium">{claimData.type.replace('_', ' ')}</p>
                </div>
                <div>
                  <p className="text-sm text-muted-foreground">Date</p>
                  <p className="font-medium">{claimData.incidentDate || 'Not provided'}</p>
                </div>
                <div className="col-span-2">
                  <p className="text-sm text-muted-foreground">Location</p>
                  <p className="font-medium">{claimData.incidentLocation || 'Not provided'}</p>
                </div>
                <div className="col-span-2">
                  <p className="text-sm text-muted-foreground">Description</p>
                  <p className="font-medium text-sm">{claimData.description || 'Not provided'}</p>
                </div>
                <div className="col-span-2">
                  <p className="text-sm text-muted-foreground">Amount</p>
                  <p className="font-medium text-lg text-primary">${claimData.claimedAmount || '0.00'}</p>
                </div>
              </div>
            </div>
          </div>
        )}

        {step === 4 && (
          <div className="text-center py-12 space-y-4">
            <div className="inline-flex w-24 h-24 rounded-full bg-emerald-500/10 items-center justify-center text-emerald-500 mb-4 animate-bounce">
              <CheckCircle2 size={48} />
            </div>
            <h2 className="text-3xl font-bold">Claim Submitted!</h2>
            <p className="text-muted-foreground max-w-md mx-auto">
              Your claim has been securely filed. Our AI is currently analyzing your submission and documents. You will receive a notification shortly with the initial assessment.
            </p>
            <div className="pt-8">
              <Button onClick={() => navigate('/dashboard')} size="lg">
                Return to Dashboard
              </Button>
            </div>
          </div>
        )}

        {step < 4 && (
          <div className="flex items-center justify-between mt-12 pt-6 border-t border-border">
            <Button variant="ghost" onClick={handleBack} disabled={step === 1}>
              Back
            </Button>
            
            {step < 3 ? (
              <Button onClick={handleNext}>Continue</Button>
            ) : (
              <Button onClick={handleSubmit} disabled={loading} className="bg-primary shadow-lg shadow-primary/20">
                {loading ? 'Submitting...' : 'Submit Claim'}
              </Button>
            )}
          </div>
        )}
      </div>
    </div>
  );
}
