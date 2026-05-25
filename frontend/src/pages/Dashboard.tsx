import { FilePlus, Activity, ShieldCheck, AlertTriangle } from 'lucide-react';
import { useNavigate } from 'react-router-dom';
import { Button } from '../components/ui/button';
import React from 'react';

export function Dashboard() {
  const navigate = useNavigate();
  
  return (
    <div className="space-y-8 animate-in fade-in slide-in-from-bottom-4 duration-500">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold tracking-tight">Welcome back!</h1>
          <p className="text-muted-foreground mt-1">Here's what's happening with your policies and claims.</p>
        </div>
        <Button onClick={() => navigate('/claims/new')} size="lg" className="shadow-lg shadow-primary/20">
          <FilePlus className="mr-2 h-5 w-5" />
          File a Claim
        </Button>
      </div>

      <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
        <StatCard title="Active Policies" value="1" icon={<ShieldCheck className="text-emerald-500" />} />
        <StatCard title="Open Claims" value="0" icon={<Activity className="text-blue-500" />} />
        <StatCard title="Total Settled" value="₹0" icon={<ShieldCheck className="text-indigo-500" />} />
        <StatCard title="Action Required" value="0" icon={<AlertTriangle className="text-amber-500" />} />
      </div>

      <div className="grid gap-6 md:grid-cols-2">
        <div className="bg-card border border-border rounded-xl p-6 shadow-sm">
          <h3 className="text-lg font-semibold mb-4">Recent Activity</h3>
          <div className="flex flex-col items-center justify-center py-12 text-center">
            <div className="w-16 h-16 bg-accent rounded-full flex items-center justify-center mb-4">
              <Activity className="h-8 w-8 text-muted-foreground" />
            </div>
            <h4 className="font-medium">No recent activity</h4>
            <p className="text-sm text-muted-foreground mt-1">When you file a claim, updates will appear here.</p>
          </div>
        </div>
        <div className="bg-card border border-border rounded-xl p-6 shadow-sm">
          <h3 className="text-lg font-semibold mb-4">Your Policies</h3>
          <div className="space-y-4">
            <div className="flex items-center justify-between p-4 border border-border rounded-lg bg-background/50 hover:bg-accent transition-colors cursor-pointer">
              <div className="flex items-center gap-4">
                <div className="w-10 h-10 rounded-full bg-blue-500/10 flex items-center justify-center text-blue-500">
                  <ShieldCheck size={20} />
                </div>
                <div>
                  <p className="font-medium">Auto Insurance</p>
                  <p className="text-xs text-muted-foreground">POL-2026-102945</p>
                </div>
              </div>
              <div className="text-right">
                <div className="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-emerald-500/10 text-emerald-500">
                  Active
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

function StatCard({ title, value, icon }: { title: string, value: string, icon: React.ReactNode }) {
  return (
    <div className="bg-card border border-border rounded-xl p-6 shadow-sm hover:shadow-md transition-shadow">
      <div className="flex items-center justify-between mb-4">
        <h3 className="text-sm font-medium text-muted-foreground">{title}</h3>
        {icon}
      </div>
      <div className="text-3xl font-bold">{value}</div>
    </div>
  );
}
